"""Genera las aldeas irlandesas (sustituyen a las vanilla) y criollas (~1650). Uso: python3 tools/generate_villages.py"""
import json, os, sys
sys.path.insert(0, os.path.dirname(__file__))
from structlib import Piece

RES = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "data")
OWN = os.path.join(RES, "wildwood")

def dump(path, obj):
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "w") as f:
        json.dump(obj, f, indent=1)

# wall, base, post, floor, roof (stairs or None=thatch), ridge, wood, path, ground
def P(wall, base, post, floor, roof, ridge, wood="spruce", path="dirt_path", ground="grass_block", crop="potatoes"):
    return dict(wall=wall, base=base, post=post, floor=floor, roof=roof, ridge=ridge, wood=wood, path=path,
                ground=ground, crop=crop)

THATCH = "hay_block[axis=x]"
IRISH = {
    "plains": P("cobblestone", "mossy_cobblestone", "oak_log", "oak_planks", None, THATCH, "oak"),
    "taiga": P("mossy_cobblestone", "cobblestone", "spruce_log", "spruce_planks", None, THATCH),
    "desert": P("sandstone", "cobblestone", "stripped_oak_log", "oak_planks", None, THATCH, "oak", "gravel", "sand"),
    "savanna": P("stone_bricks", "cobblestone", "acacia_log", "acacia_planks", None, THATCH, "acacia"),
    "snowy": P("stone", "cobblestone", "spruce_log", "spruce_planks", None, THATCH),
}
CRIOLLO = {  # nombres neutros: ninguna ciudad real aparece en el juego
    "central": P("white_terracotta", "mud_bricks", "stripped_oak_log", "packed_mud", "brick", "bricks", "oak", crop="wheat"),
    "frontier": P("mud_bricks", "cobblestone", "spruce_log", "spruce_planks", "brick", "bricks", crop="wheat"),
    "north": P("cut_sandstone", "stone", "stripped_acacia_log", "smooth_stone", "brick", "bricks", "acacia", crop="carrots"),
    "south": P("spruce_planks", "cobblestone", "spruce_log", "spruce_planks", "dark_oak", "dark_oak_planks"),
    "chiloe": P("stripped_spruce_wood", "cobblestone", "spruce_log", "spruce_planks", "spruce", "spruce_planks"),
}

def villager(p, x, y, z, criollo):
    data = {"id": "minecraft:villager"}
    if criollo:
        data = {"id": "wildwood:culture_villager", "Region": REGION[0], "Tags": ["wildwood_criollo"]}
    p.entities.append((x + 0.5, y, z + 0.5, data))

def mob(p, x, y, z, kind):
    p.entities.append((x + 0.5, y, z + 0.5, {"id": "minecraft:" + kind}))

def base(sx, sy, sz, ground):
    p = Piece(sx, sy, sz)
    p.fill(0, 0, 0, sx - 1, 0, sz - 1, ground)
    p.fill(0, 1, 0, sx - 1, sy - 1, sz - 1, "air")
    return p

def door_link(p, x, s):
    p.set(x, 0, 0, s["path"])
    p.jigsaw(x, 0, 0, "north_up", "wildwood:door", "minecraft:empty", "minecraft:empty", "minecraft:" + s["path"])

def roof(p, s, x1, x2, z1, z2, y):
    """Tejado a dos aguas con la cumbrera a lo largo de X; incluye los hastiales."""
    i = 0
    while z1 + i < z2 - i:
        for x in range(x1, x2 + 1):
            if s["roof"]:
                p.set(x, y + i, z1 + i, s["roof"] + "_stairs[facing=south]")
                p.set(x, y + i, z2 - i, s["roof"] + "_stairs[facing=north]")
            else:
                p.set(x, y + i, z1 + i, THATCH)
                p.set(x, y + i, z2 - i, THATCH)
        for z in range(z1 + i + 1, z2 - i):
            p.set(x1 + 1, y + i, z, s["wall"])
            p.set(x2 - 1, y + i, z, s["wall"])
        i += 1
    if z1 + i == z2 - i:
        for x in range(x1, x2 + 1):
            p.set(x, y + i, z1 + i, s["ridge"])

def house(s, criollo, large=False, job="composter", loot=True):
    w = 11 if large else 9
    p = base(w, 10, 9, s["ground"])
    x1, x2, z1, z2 = 1, w - 2, 2, 7
    p.fill(x1, 0, z1, x2, 0, z2, s["floor"])
    p.fill(x1, 1, z1, x2, 1, z2, s["base"])
    p.fill(x1, 2, z1, x2, 3, z2, s["wall"])
    p.fill(x1 + 1, 1, z1 + 1, x2 - 1, 3, z2 - 1, "air")
    for x in (x1, x2):
        for z in (z1, z2):
            p.fill(x, 1, z, x, 3, z, s["post"])
    door = w // 2
    p.set(door, 0, 1, s["path"])
    p.set(door, 1, z1, f"{s['wood']}_door[facing=south,half=lower]")
    p.set(door, 2, z1, f"{s['wood']}_door[facing=south,half=upper]")
    for x in (x1 + 2, x2 - 2):
        p.set(x, 2, z1, "glass_pane[east=true,west=true]")
        p.set(x, 2, z2, "glass_pane[east=true,west=true]")
    p.fill(x1, 4, z1, x2, 4, z1, s["post"].replace("_log", "_planks").replace("stripped_", ""))
    p.fill(x1, 4, z2, x2, 4, z2, s["post"].replace("_log", "_planks").replace("stripped_", ""))
    roof(p, s, 0, w - 1, 1, 8, 4)
    beds = [x1 + 1, x2 - 1] if large else [x1 + 1]
    for i, x in enumerate(beds):
        color = "red" if criollo else "green"
        p.set(x, 1, z2 - 2, f"{color}_bed[facing=south,part=foot]")
        p.set(x, 1, z2 - 1, f"{color}_bed[facing=south,part=head]")
        villager(p, x, 1, z1 + 1, criollo)
    p.set(door, 1, z2 - 1, job)
    p.set(door + 1, 1, z2 - 1, "crafting_table")
    p.set(door + 1, 2, z2 - 1, "lantern")
    if loot:
        p.set(door - 1, 1, z2 - 1, "chest[facing=north]", nbt={"LootTable": "minecraft:chests/village/village_plains_house"})
    if not criollo:  # chimenea de piedra
        p.fill(x2, 1, 4, x2, 8, 4, "cobblestone")
        p.set(x2, 9, 4, "campfire[lit=true,facing=north]")
    door_link(p, door, s)
    return p

def pen(s, criollo, animals):
    p = base(9, 6, 9, s["ground"])
    p.ring(1, 1, 2, 7, 7, f"{s['wood']}_fence")
    p.set(4, 1, 2, f"{s['wood']}_fence_gate[facing=south]")
    for x in (1, 4):  # establo techado al fondo
        for xx in (x, x + 3):
            p.fill(xx, 1, 6, xx, 3, 6, s["post"])
    p.fill(1, 4, 5, 7, 4, 7, THATCH if not s["roof"] else s["roof"] + "_planks" if s["roof"] == "dark_oak" else "bricks")
    p.set(2, 1, 6, "hay_block")
    p.set(6, 1, 6, "water_cauldron[level=3]")
    for i, kind in enumerate(animals):
        mob(p, 2 + i, 1, 4, kind)
    door_link(p, 4, s)
    return p

def garden(s, criollo):
    p = base(9, 4, 9, s["ground"])
    p.fill(1, 0, 2, 7, 0, 7, "farmland[moisture=7]")
    p.fill(4, 0, 2, 4, 0, 7, "water")
    for x in (1, 2, 3, 5, 6, 7):
        for z in range(2, 8):
            p.set(x, 1, z, f"{s['crop']}[age=3]")
    p.ring(0, 1, 1, 8, 8, f"{s['wood']}_fence")
    p.set(4, 1, 1, f"{s['wood']}_fence_gate[facing=south]")
    p.set(1, 1, 8, "composter")
    villager(p, 1, 1, 1, criollo) if False else None
    door_link(p, 4, s)
    return p

def church(s, criollo):
    p = base(9, 14, 13, s["ground"])
    p.fill(1, 0, 2, 7, 0, 11, s["floor"])
    p.fill(1, 1, 2, 7, 5, 11, s["wall"])
    p.fill(2, 1, 3, 6, 5, 10, "air")
    p.fill(4, 1, 2, 4, 2, 2, "air")
    for z in (5, 8):
        for x in (1, 7):
            p.fill(x, 2, z, x, 3, z, "glass")
    i = 0
    while i < 4:  # tejado con la cumbrera a lo largo de Z
        for z in range(2, 12):
            left = (s["roof"] + "_stairs[facing=east]") if s["roof"] else THATCH
            right = (s["roof"] + "_stairs[facing=west]") if s["roof"] else THATCH
            p.set(0 + i, 5 + i, z, left)
            p.set(8 - i, 5 + i, z, right)
        for x in range(i + 1, 8 - i):
            p.set(x, 5 + i, 2, s["wall"])
            p.set(x, 5 + i, 11, s["wall"])
        i += 1
    p.fill(4, 9, 2, 4, 9, 11, s["ridge"])
    p.fill(4, 10, 2, 4, 12, 2, s["post"])   # cruz en la fachada
    p.set(3, 11, 2, s["wall"])
    p.set(5, 11, 2, s["wall"])
    for z in (5, 7):
        for x in (2, 3, 5, 6):
            p.set(x, 1, z, f"{s['wood']}_stairs[facing=south]")
    p.set(4, 1, 10, "lectern[facing=north]")
    p.set(2, 1, 10, "lantern")
    p.set(6, 1, 10, "lantern")
    villager(p, 4, 1, 9, criollo)
    door_link(p, 4, s)
    return p

def tower(s):
    p = base(7, 11, 7, s["ground"])
    for x in (1, 5):
        for z in (2, 6):
            p.fill(x, 1, z, x, 9, z, "spruce_log")
    p.fill(1, 6, 2, 5, 6, 6, "spruce_planks")
    p.ring(1, 7, 2, 5, 6, "spruce_fence")
    p.fill(3, 1, 4, 3, 6, 4, "spruce_log")
    p.fill(3, 1, 3, 3, 6, 3, "ladder[facing=north]")
    p.set(3, 7, 3, "air")
    p.fill(1, 10, 2, 5, 10, 6, "spruce_planks")
    p.set(4, 7, 5, "lantern")
    door_link(p, 3, s)
    return p

def plaza(s, criollo, fort):
    p = base(17, 8, 17, s["ground"])
    p.fill(1, 0, 1, 15, 0, 15, s["path"])
    if criollo:
        p.fill(4, 0, 4, 12, 0, 12, "cobblestone")
    for x in range(6, 9):  # pozo, apartado del centro para dejar paso
        for z in range(6, 9):
            p.set(x, 1, z, "cobblestone")
    p.set(7, 0, 7, "water")
    p.set(7, 1, 7, "water")
    for x, z in ((6, 6), (8, 8), (6, 8), (8, 6)):
        p.fill(x, 2, z, x, 3, z, f"{s['wood']}_fence")
    p.fill(6, 4, 6, 8, 4, 8, f"{s['wood']}_slab")
    p.fill(11, 1, 5, 11, 2, 5, "cobblestone_wall")
    p.set(11, 3, 5, "bell[attachment=floor,facing=north]")
    for x, z in ((2, 2), (14, 2), (2, 14), (14, 14)):
        p.fill(x, 1, z, x, 2, z, f"{s['wood']}_fence")
        p.set(x, 3, z, "lantern")
        if not criollo:
            p.set(x + (1 if x < 8 else -1), 1, z, "fern")  if False else None
    if not criollo:
        mob(p, 11, 1, 11, "iron_golem")
    if fort:  # empalizada en las esquinas, sin cerrar las calles
        for a in range(0, 17):
            if a < 6 or a > 10:
                for x, z in ((a, 0), (a, 16), (0, a), (16, a)):
                    p.fill(x, 1, z, x, 3, z, "spruce_log")
    for i, (x, z, o) in enumerate(((8, 0, "north_up"), (8, 16, "south_up"), (0, 8, "west_up"), (16, 8, "east_up"))):
        p.jigsaw(x, 0, z, o, "wildwood:plaza", "wildwood:street", STREETS[0], "minecraft:" + s["path"])
    villager(p, 4, 1, 11, criollo)
    return p

def street(s, streets, houses):
    p = Piece(13, 2, 3)
    p.fill(0, 0, 0, 12, 0, 2, s["path"])
    p.fill(0, 1, 0, 12, 1, 2, "air")
    final = "minecraft:" + s["path"]
    p.jigsaw(0, 0, 1, "west_up", "wildwood:street", "minecraft:empty", "minecraft:empty", final)
    p.jigsaw(12, 0, 1, "east_up", "wildwood:end", "wildwood:street", streets, final)
    p.jigsaw(6, 0, 0, "north_up", "wildwood:side", "wildwood:door", houses, final)
    p.jigsaw(6, 0, 2, "south_up", "wildwood:side", "wildwood:door", houses, final)
    return p

def pool(name, entries, projection="rigid", fallback="minecraft:empty"):
    dump(f"{OWN}/worldgen/template_pool/{name}.json", {"fallback": fallback, "elements": [
        {"weight": w, "element": {"element_type": "minecraft:single_pool_element", "location": f"wildwood:{loc}",
                                  "processors": "minecraft:empty", "projection": projection}} for loc, w in entries]})

STREETS = [""]
REGION = ["criollo_central"]

def build(prefix, s, criollo, fort, biomes, structure_path):
    STREETS[0] = f"wildwood:{prefix}/streets"
    if criollo:
        REGION[0] = "criollo_" + prefix.split("/")[1]
    animals = ["sheep", "sheep", "cow"] if not criollo else ["horse", "cow", "chicken"]
    pieces = {
        "house": (house(s, criollo, job="composter"), 6),
        "house_large": (house(s, criollo, large=True, job="loom"), 4),
        "workshop": (house(s, criollo, job="smithing_table"), 2),
        "kitchen": (house(s, criollo, job="smoker", loot=False), 2),
        "stable": (pen(s, criollo, animals), 3),
        "garden": (garden(s, criollo), 3),
        "church": (church(s, criollo), 1),
    }
    if fort:
        pieces["tower"] = (tower(s), 2)
    for job in ("barrel", "lectern", "brewing_stand", "cartography_table", "grindstone", "blast_furnace",
                "stonecutter", "fletching_table", "cauldron"):
        if criollo:
            pieces["job_" + job] = (house(s, criollo, job=job, loot=False), 1)
    pieces["plaza"] = (plaza(s, criollo, fort), 0)
    pieces["street"] = (street(s, f"wildwood:{prefix}/streets", f"wildwood:{prefix}/houses"), 0)
    os.makedirs(f"{OWN}/structures/{prefix}", exist_ok=True)
    for name, (piece, _) in pieces.items():
        piece.save(f"{OWN}/structures/{prefix}/{name}.nbt")
    pool(f"{prefix}/plaza", [(f"{prefix}/plaza", 1)])
    pool(f"{prefix}/houses", [(f"{prefix}/{n}", w) for n, (_, w) in pieces.items() if w])
    pool(f"{prefix}/streets", [(f"{prefix}/street", 1)], "terrain_matching", f"wildwood:{prefix}/houses")
    dump(structure_path, {"type": "minecraft:jigsaw", "biomes": biomes, "step": "surface_structures",
         "spawn_overrides": {}, "terrain_adaptation": "beard_thin", "start_pool": f"wildwood:{prefix}/plaza", "size": 4,
         "start_height": {"absolute": 0}, "project_start_to_heightmap": "WORLD_SURFACE_WG",
         "max_distance_from_center": 80, "use_expansion_hack": False})

for biome, s in IRISH.items():
    build(f"irish/{biome}", s, False, False, f"#minecraft:has_structure/village_{biome}",
          f"{RES}/minecraft/worldgen/structure/village_{biome}.json")

CRIOLLO_BIOMES = {
    "central": ["wildwood:mediterranean_woodland"],
    "frontier": ["wildwood:patagonian_steppe", "minecraft:sunflower_plains"],
    "north": ["wildwood:andean_altiplano", "minecraft:savanna_plateau"],
    "south": ["wildwood:valdivian_temperate_rainforest", "wildwood:magellanic_forest"],
    "chiloe": ["minecraft:old_growth_pine_taiga", "minecraft:old_growth_spruce_taiga"],
}
for name, s in CRIOLLO.items():
    dump(f"{OWN}/tags/worldgen/biome/has_structure/criollo_{name}.json", {"replace": False, "values": [
        {"id": b, "required": False} for b in CRIOLLO_BIOMES[name]]})
    build(f"criollo/{name}", s, True, name in ("frontier", "south"),
          f"#wildwood:has_structure/criollo_{name}", f"{OWN}/worldgen/structure/criollo_{name}.json")
dump(f"{OWN}/worldgen/structure_set/criollo.json", {
    "structures": [{"structure": f"wildwood:criollo_{n}", "weight": 1} for n in CRIOLLO],
    "placement": {"type": "minecraft:random_spread", "spacing": 30, "separation": 10, "salt": 16501650,
                  "exclusion_zone": {"other_set": "minecraft:villages", "chunk_count": 8}}})
dump(f"{OWN}/tags/worldgen/structure/criollo.json", {"values": [f"wildwood:criollo_{n}" for n in CRIOLLO]})
print("ok")
