"""Base común de generate_greece.py y generate_egypt.py: piezas, habitantes, ruinas y JSON de generación.
Convención: cada edificio mira al norte (su entrada está en z=0, x=centro) y y=0 es el nivel del suelo."""
import json, os, random, sys
sys.path.insert(0, os.path.dirname(__file__))
from structlib import Piece

RES = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources")
OWN = os.path.join(RES, "data", "wildwood")
AIR = "minecraft:air"

# oficio -> (profesión vanilla, bloque de trabajo)
JOBS = {
    "farmer": ("farmer", "composter"), "priest": ("cleric", "brewing_stand"), "scholar": ("librarian", "lectern"),
    "merchant": ("cartographer", "cartography_table"), "weaver": ("shepherd", "loom"),
    "mason": ("mason", "stonecutter"), "smith": ("toolsmith", "smithing_table"),
    "soldier": ("weaponsmith", "grindstone[face=floor,facing=north]"), "armorer": ("armorer", "blast_furnace"),
    "archer": ("fletcher", "fletching_table"), "fisher": ("fisherman", "barrel[facing=up]"),
    "cook": ("butcher", "smoker"), "tanner": ("leatherworker", "cauldron"),
    "citizen": ("none", None), "child": ("none", None),
}


def dump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w", encoding="utf-8") as f:
        json.dump(obj, f, indent=1, ensure_ascii=False)


class Build(Piece):
    """Una pieza con suelo, aire y utensilios. `culture` y `region` visten a sus habitantes."""

    def __init__(self, sx, sy, sz, ground, culture, region, air=True):
        super().__init__(sx, sy, sz)
        self.culture, self.region = culture, region
        if ground:
            self.fill(0, 0, 0, sx - 1, 0, sz - 1, ground)
        if air:
            self.fill(0, 1, 0, sx - 1, sy - 1, sz - 1, "air")

    def get(self, x, y, z):
        b = self.blocks.get((x, y, z))
        return b[0] if b else None

    def stair(self, x, y, z, block, facing, half="bottom"):
        self.set(x, y, z, f"{block}[facing={facing},half={half},shape=straight]")

    def bed(self, x, y, z, facing="south", color="white"):
        dx, dz = {"south": (0, 1), "north": (0, -1), "east": (1, 0), "west": (-1, 0)}[facing]
        self.set(x, y, z, f"{color}_bed[facing={facing},part=foot]")
        self.set(x + dx, y, z + dz, f"{color}_bed[facing={facing},part=head]")

    def chest(self, x, y, z, loot, facing="north"):
        self.set(x, y, z, f"chest[facing={facing}]", nbt={"LootTable": f"wildwood:chests/{loot}"})

    def person(self, x, y, z, role, work=None, level=1):
        """Aldeano cultural; si su oficio tiene bloque de trabajo y se da `work`, se coloca allí."""
        profession, block = JOBS[role]
        data = {"id": "wildwood:culture_villager", "Region": f"{self.culture}_{self.region}",
                "CustomName": json.dumps({"translate": f"role.wildwood.{self.culture}.{role}"}),
                "VillagerData": {"profession": f"minecraft:{profession}", "level": level, "type": "minecraft:plains"}}
        if role == "child":
            data["Age"] = -24000
        if work and block:
            self.set(*work, block)
        self.entities.append((x + 0.5, y, z + 0.5, data))

    def animal(self, x, y, z, kind):
        self.entities.append((x + 0.5, y, z + 0.5, {"id": f"minecraft:{kind}"}))

    def entry(self, x, path):
        """Jigsaw de la entrada (borde norte)."""
        self.jigsaw(x, 0, 0, "north_up", "wildwood:door", "minecraft:empty", "minecraft:empty", "minecraft:" + path)

    def paste(self, sub, ox, oy, oz):
        """Copia otra pieza dentro de esta (sin sus jigsaws ni su aire)."""
        for (x, y, z), (name, props, nbt) in sub.blocks.items():
            if name == AIR:
                continue
            if name == "minecraft:jigsaw":
                name, props, nbt = nbt["final_state"], {}, None
            self.blocks[(x + ox, y + oy, z + oz)] = (name, dict(props), nbt)
        for (x, y, z, data) in sub.entities:
            self.entities.append((x + ox, y + oy, z + oz, data))


def ruin(p, seed, swaps, debris, severity=0.5):
    """Versión abandonada: sin habitantes, muros caídos (más cuanto más arriba), grietas, escombros y arena."""
    rng = random.Random(seed)
    out = Build(*p.size, None, getattr(p, "culture", ""), getattr(p, "region", ""), air=False)
    top = max(1, p.size[1] - 1)
    for (x, y, z), (name, props, nbt) in sorted(p.blocks.items()):
        props = dict(props)
        if name in (AIR, "minecraft:jigsaw"):
            out.blocks[(x, y, z)] = (name, props, nbt)
            continue
        if y > 0:
            gone = severity * (0.25 + 1.3 * y / top)
            if name.endswith(("_bed", "_carpet", "candle", "torch", "campfire", "awning", "_mat", "bell")) \
                    or name.endswith(("lectern", "loom", "composter", "brewing_stand", "_table", "smoker")):
                gone = 1.0 if name.endswith("_bed") else 0.8
            if rng.random() < gone:
                out.blocks[(x, y, z)] = (AIR, {}, None)
                continue
        short = name.split(":")[1] if name.startswith("minecraft:") else name
        if short in swaps and rng.random() < 0.55:
            new = swaps[short]
            name = new if ":" in new else "minecraft:" + new
        if name != "minecraft:chest":
            nbt = None if name != "minecraft:jigsaw" else nbt
        out.blocks[(x, y, z)] = (name, props, nbt)
    sx, sy, sz = p.size
    for x in range(sx):
        for z in range(sz):
            if rng.random() < 0.10 and out.get(x, 1, z) == AIR and out.get(x, 0, z) not in (None, "minecraft:water"):
                out.set(x, 1, z, rng.choice(debris))
    return out


def pool(name, entries, projection="rigid"):
    dump(f"{OWN}/worldgen/template_pool/{name}.json", {"fallback": "minecraft:empty", "elements": [
        {"weight": w, "element": {"element_type": "minecraft:single_pool_element", "location": f"wildwood:{loc}",
                                  "processors": "minecraft:empty", "projection": projection}} for loc, w in entries]})


def save(path, piece):
    full = f"{OWN}/structures/{path}.nbt"
    os.makedirs(os.path.dirname(full), exist_ok=True)
    piece.save(full)


def street(path_block, length, sides, end_pool=None, deco=None):
    """Calle de 3 de ancho. sides = [(x, 'north'|'south', pool)]; end_pool = edificio al final."""
    p = Piece(length, 6, 5)
    p.fill(0, 0, 1, length - 1, 0, 3, path_block)
    final = path_block if ":" in path_block else "minecraft:" + path_block
    p.jigsaw(0, 0, 2, "west_up", "wildwood:street", "minecraft:empty", "minecraft:empty", final)
    if end_pool:
        p.jigsaw(length - 1, 0, 2, "east_up", "wildwood:end", "wildwood:door" if not end_pool.endswith("/lanes")
                 else "wildwood:street", end_pool, final)
    for x, side, target in sides:
        z, o = (0, "north_up") if side == "north" else (4, "south_up")
        p.set(x, 0, 2 + (-1 if side == "north" else 1), path_block)
        p.jigsaw(x, 0, z, o, "wildwood:side", "wildwood:street" if target.endswith("/lanes") else "wildwood:door",
                 target, final)
    if deco:
        deco(p, length)
    return p


def plaza_exits(p, mid, size, pools, path):
    """Cuatro salidas de una plaza cuadrada: pools = (norte, este, sur, oeste)."""
    final = path if ":" in path else "minecraft:" + path
    for (x, z, o), target in zip(((mid, 0, "north_up"), (size - 1, mid, "east_up"),
                                  (mid, size - 1, "south_up"), (0, mid, "west_up")), pools):
        p.jigsaw(x, 0, z, o, "wildwood:plaza", "wildwood:street", target, final)


def structure(name, start, biomes, size=5, height=0, distance=116, adapt="beard_thin"):
    dump(f"{OWN}/worldgen/structure/{name}.json", {
        "type": "minecraft:jigsaw", "biomes": f"#wildwood:has_structure/{name}", "step": "surface_structures",
        "spawn_overrides": {}, "terrain_adaptation": adapt, "start_pool": f"wildwood:{start}", "size": size,
        "start_height": {"absolute": height}, "project_start_to_heightmap": "WORLD_SURFACE_WG",
        "max_distance_from_center": distance, "use_expansion_hack": False})
    dump(f"{OWN}/tags/worldgen/biome/has_structure/{name}.json", {"values": biomes})


def structure_set(name, weighted, spacing, separation, salt):
    dump(f"{OWN}/worldgen/structure_set/{name}.json", {
        "structures": [{"structure": f"wildwood:{n}", "weight": w} for n, w in weighted],
        "placement": {"type": "minecraft:random_spread", "spacing": spacing, "separation": separation, "salt": salt,
                      "exclusion_zone": {"other_set": "minecraft:villages", "chunk_count": 8}}})


def loot(name, entries, rolls=(3, 6)):
    """entries = [(item, min, max, peso)]"""
    dump(f"{OWN}/loot_tables/chests/{name}.json", {"type": "minecraft:chest", "pools": [{
        "rolls": {"min": rolls[0], "max": rolls[1]}, "entries": [
            {"type": "minecraft:item", "name": f"minecraft:{i}", "weight": w,
             "functions": [{"function": "minecraft:set_count", "count": {"min": a, "max": b}}]}
            for i, a, b, w in entries]}]})


def lang(entries):
    """entries = {clave: (español, inglés)}"""
    for code, i in (("es_cl", 0), ("es_es", 0), ("en_us", 1)):
        path = f"{RES}/assets/wildwood/lang/{code}.json"
        with open(path, encoding="utf-8") as f:
            data = json.load(f)
        data.update({k: v[i] for k, v in entries.items()})
        dump(path, data)
