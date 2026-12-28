"""Pueblos griegos y egipcios y laberinto del Minotauro. Uso: python3 tools/generate_ancient.py"""
import random
from generate_villages import *   # reutiliza Piece, pool y dump
from structlib import item

GREEK = dict(wall="smooth_quartz", base="stone_bricks", floor="polished_andesite", trim="cut_copper", path="gravel",
             ground="grass_block", accent="blue_glazed_terracotta", type="wildwood:greek", stair="brick_stairs", col="quartz_pillar")
EGYPT = dict(wall="smooth_sandstone", base="cut_sandstone", floor="sandstone", trim="chiseled_sandstone", path="cut_sandstone",
             ground="sand", accent="orange_terracotta", type="wildwood:egyptian", stair="sandstone_stairs", col="cut_sandstone")

def person(p, x, y, z, s):
    p.entities.append((x + .5, y, z + .5, {"id": "minecraft:villager",
        "VillagerData": {"type": s["type"], "profession": "minecraft:none", "level": 1}}))

def column(p, x, z, h, s, order="doric"):
    p.set(x, 1, z, s["trim"])
    p.fill(x, 2, z, x, h - 1, z, s["col"])
    cap = {"doric": "smooth_stone_slab[type=top]" , "ionic": "chiseled_quartz_block",
           "corinthian": "flowering_azalea_leaves[persistent=true]", "papyrus": "green_terracotta"}[order]
    p.set(x, h, z, cap)

def dwelling(s, egypt, job):
    p = base(11, 9, 11, s["ground"])
    p.fill(1, 0, 2, 9, 0, 9, s["floor"])
    p.fill(1, 1, 2, 9, 4, 9, s["wall"])
    p.fill(2, 1, 3, 8, 4, 8, "air")
    p.fill(1, 1, 2, 9, 1, 9, s["base"]); p.fill(2, 1, 3, 8, 1, 8, "air")
    p.fill(1, 5, 2, 9, 5, 9, s["base"])
    p.fill(4, 5, 4, 6, 5, 6, "air")                       # patio abierto
    p.fill(5, 0, 5, 5, 0, 5, "water")
    p.fill(5, 1, 2, 5, 2, 2, "air")
    for x in (3, 7):
        p.set(x, 3, 2, s["accent"]); p.set(x, 2, 9, "air")
    for x, z in ((4, 4), (6, 4), (4, 6), (6, 6)):
        column(p, x, z, 4, s, "papyrus" if egypt else "ionic")
    p.set(2, 1, 8, "red_bed[facing=east,part=foot]"); p.set(3, 1, 8, "red_bed[facing=east,part=head]")
    p.set(8, 1, 8, job)
    p.set(8, 1, 3, "decorated_pot"); p.set(2, 1, 3, "decorated_pot")
    p.set(2, 1, 6, "lantern")
    p.set(7, 1, 8, "chest[facing=north]", nbt={"LootTable": "minecraft:chests/village/village_desert_house"})
    if egypt:
        for x in range(1, 10, 2):
            p.set(x, 6, 2, s["trim"]); p.set(x, 6, 9, s["trim"])
    person(p, 3, 1, 5, s)
    door_link(p, 5, s)
    p.set(5, 0, 1, s["path"])
    return p

def temple(s, egypt):
    p = base(13, 12, 17, s["ground"])
    p.fill(1, 1, 3, 11, 1, 15, s["base"])
    for x in range(4, 9):
        p.set(x, 1, 2, s["stair"] + "[facing=south]")
    for z in (4, 7, 10, 13):
        for x in (2, 10):
            column(p, x, z, 7, s, "papyrus" if egypt else "doric")
    for x in (4, 8):
        column(p, x, 4, 7, s, "papyrus" if egypt else "corinthian")
    p.fill(4, 2, 9, 8, 6, 14, s["wall"]); p.fill(5, 2, 10, 7, 6, 13, "air"); p.fill(6, 2, 9, 6, 3, 9, "air")
    p.fill(1, 8, 3, 11, 8, 15, s["trim"] if egypt else s["wall"])
    if not egypt:                                          # fronton escalonado
        for i in range(1, 4):
            p.fill(1 + i * 2 - 1, 8 + i, 3, 11 - i * 2 + 1, 8 + i, 15, s["wall"])
    p.set(6, 2, 13, "gold_block"); p.set(6, 3, 13, "chiseled_sandstone" if egypt else "chiseled_quartz_block")
    p.set(5, 2, 13, "lantern"); p.set(7, 2, 13, "lantern")
    p.set(5, 2, 10, "lectern[facing=south]")
    person(p, 6, 2, 11, s)
    door_link(p, 6, s); p.set(6, 0, 1, s["path"])
    return p

def monument(s, egypt):
    p = base(9, 14, 9, s["ground"])
    p.fill(2, 1, 3, 6, 1, 7, s["base"])
    if egypt:   # obelisco
        p.fill(3, 2, 4, 5, 3, 6, s["trim"])
        p.fill(4, 4, 5, 4, 11, 5, s["col"]); p.set(4, 7, 5, s["trim"]); p.set(4, 12, 5, "gold_block")
    else:       # estatua
        p.fill(3, 2, 4, 5, 2, 6, s["trim"])
        p.fill(4, 3, 5, 4, 4, 5, "diorite_wall"); p.fill(4, 5, 5, 4, 6, 5, "polished_diorite")
        p.set(3, 6, 5, "diorite_wall"); p.set(5, 6, 5, "diorite_wall"); p.set(4, 7, 5, "carved_pumpkin[facing=north]")
    door_link(p, 4, s)
    return p

def market(s, egypt):
    p = base(11, 7, 9, s["ground"])
    p.fill(1, 0, 1, 9, 0, 7, s["path"])
    for i, color in enumerate(("red", "blue", "yellow") if egypt else ("white", "blue", "white")):
        x = 1 + i * 3
        for xx in (x, x + 2):
            p.fill(xx, 1, 6, xx, 3, 6, "oak_fence")
        p.fill(x, 4, 4, x + 2, 4, 6, color + "_wool")
        p.set(x + 1, 1, 5, "barrel[facing=up]"); p.set(x, 1, 5, "decorated_pot")
    person(p, 2, 1, 7, s); person(p, 8, 1, 7, s)
    door_link(p, 5, s)
    return p

def agora(s, egypt, streets):
    p = base(17, 7, 17, s["ground"])
    p.fill(1, 0, 1, 15, 0, 15, s["path"])
    for x in range(4, 13):                                 # mosaico
        for z in range(4, 13):
            if (x + z) % 2: p.set(x, 0, z, s["accent"])
    p.ring(6, 1, 6, 10, 10, s["base"])
    p.fill(7, 1, 7, 9, 1, 9, "water"); p.fill(8, 1, 8, 8, 2, 8, s["col"]); p.set(8, 3, 8, "water")
    for x, z in ((2, 2), (14, 2), (2, 14), (14, 14)):
        column(p, x, z, 4, s, "papyrus" if egypt else "doric"); p.set(x, 5, z, "lantern")
    p.set(12, 1, 4, "bell[attachment=floor,facing=north]")
    for x, z, o in ((8, 0, "north_up"), (8, 16, "south_up"), (0, 8, "west_up"), (16, 8, "east_up")):
        p.jigsaw(x, 0, z, o, "wildwood:plaza", "wildwood:street", streets, "minecraft:" + s["path"])
    p.entities.append((4.5, 1, 4.5, {"id": "minecraft:iron_golem"}))
    person(p, 4, 1, 11, s)
    return p

def town(prefix, s, egypt, biomes, salt):
    streets, houses = f"wildwood:{prefix}/streets", f"wildwood:{prefix}/houses"
    pieces = {"house": (dwelling(s, egypt, "composter"), 6), "potter": (dwelling(s, egypt, "loom"), 3),
              "smith": (dwelling(s, egypt, "smithing_table"), 2), "market": (market(s, egypt), 3),
              "monument": (monument(s, egypt), 2), "temple": (temple(s, egypt), 1),
              "plaza": (agora(s, egypt, streets), 0), "street": (street(s, streets, houses), 0)}
    os.makedirs(f"{OWN}/structures/{prefix}", exist_ok=True)
    for n, (piece, _) in pieces.items():
        piece.save(f"{OWN}/structures/{prefix}/{n}.nbt")
    pool(f"{prefix}/plaza", [(f"{prefix}/plaza", 1)])
    pool(f"{prefix}/houses", [(f"{prefix}/{n}", w) for n, (_, w) in pieces.items() if w])
    pool(f"{prefix}/streets", [(f"{prefix}/street", 1)], "terrain_matching", houses)
    structure(prefix, biomes, f"wildwood:{prefix}/plaza", 4, 0, "beard_thin", salt, 40)

def structure(name, biomes, start, size, height, adapt, salt, spacing):
    dump(f"{OWN}/worldgen/structure/{name}.json", {"type": "minecraft:jigsaw", "biomes": f"#wildwood:has_structure/{name}",
        "step": "surface_structures", "spawn_overrides": {}, "terrain_adaptation": adapt, "start_pool": start, "size": size,
        "start_height": {"absolute": height}, "project_start_to_heightmap": "WORLD_SURFACE_WG",
        "max_distance_from_center": 80, "use_expansion_hack": False})
    dump(f"{OWN}/tags/worldgen/biome/has_structure/{name}.json", {"values": biomes})
    dump(f"{OWN}/worldgen/structure_set/{name}.json", {"structures": [{"structure": f"wildwood:{name}", "weight": 1}],
        "placement": {"type": "minecraft:random_spread", "spacing": spacing, "separation": 12, "salt": salt,
                      "exclusion_zone": {"other_set": "minecraft:villages", "chunk_count": 8}}})

def labyrinth(seed):
    rng = random.Random(seed)
    n = 9; size = n * 4 + 1
    p = Piece(size, 20, size)
    p.fill(0, 0, 0, size - 1, 6, size - 1, "stone_bricks")
    def cell(cx, cz, block="air"):
        p.fill(cx * 4 + 1, 1, cz * 4 + 1, cx * 4 + 3, 4, cz * 4 + 3, block)
    def open_wall(a, b):
        (ax, az), (bx, bz) = a, b
        if ax != bx:
            x = max(ax, bx) * 4; p.fill(x, 1, az * 4 + 1, x, 4, az * 4 + 3, "air")
        else:
            z = max(az, bz) * 4; p.fill(ax * 4 + 1, 1, z, ax * 4 + 3, 4, z, "air")
    def near(c):
        return [(c[0] + dx, c[1] + dz) for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1))
                if 0 <= c[0] + dx < n and 0 <= c[1] + dz < n]
    seen, stack = {(0, 0)}, [(0, 0)]
    cell(0, 0)
    while stack:
        nxt = [c for c in near(stack[-1]) if c not in seen]
        if not nxt: stack.pop(); continue
        c = rng.choice(nxt); cell(*c); open_wall(stack[-1], c); seen.add(c); stack.append(c)
    for _ in range(10):                                    # bucles
        a = (rng.randrange(n), rng.randrange(n)); open_wall(a, rng.choice(near(a)))
    for _ in range(260):                                   # ruina
        x, y, z = rng.randrange(1, size - 1), rng.randrange(1, 6), rng.randrange(1, size - 1)
        if (x, y, z) and x % 4 == 0 or z % 4 == 0:
            p.set(x, y, z, rng.choice(("cracked_stone_bricks", "mossy_stone_bricks")))
    p.fill(13, 1, 13, 23, 5, 23, "air")                    # camara central
    p.fill(13, 0, 13, 23, 0, 23, "red_terracotta")
    for x in (14, 22):
        for z in (14, 22):
            p.fill(x, 1, z, x, 5, z, "quartz_pillar"); p.set(x, 3, z, "red_terracotta")
    for x in range(15, 22, 2):
        p.set(x, 3, 12, "chiseled_stone_bricks"); p.set(x, 3, 24, "chiseled_stone_bricks")
    loot = {"LootTable": "wildwood:chests/labyrinth"}
    p.set(18, 1, 22, "chest[facing=north]", nbt=loot)
    p.set(17, 1, 22, "gold_block"); p.set(19, 1, 22, "decorated_pot")
    p.entities.append((18.5, 1, 18.5, {"id": "wildwood:minotaur", "PersistenceRequired": 1}))
    cells = [(x, z) for x in range(n) for z in range(n) if not (3 <= x <= 5 and 3 <= z <= 5) and (x, z) != (0, 0)]
    rng.shuffle(cells)
    for cx, cz in cells[:4]:                               # cofres
        p.set(cx * 4 + 1, 1, cz * 4 + 1, "chest[facing=south]", nbt=loot)
    for cx, cz in cells[4:8]:                              # trampa de explosivos
        p.set(cx * 4 + 2, 0, cz * 4 + 2, "tnt"); p.set(cx * 4 + 2, 1, cz * 4 + 2, "stone_pressure_plate")
    for cx, cz in cells[8:14]:                             # trampa de flechas
        x, z = cx * 4 + 1, cz * 4 + 2
        p.set(x - 1, 1, z, "dispenser[facing=east]", nbt={"Items": [item(0, "minecraft:arrow", 8)]})
        p.set(x, 1, z, "stone_pressure_plate")
    for cx, cz in cells[14:30]:
        p.set(cx * 4 + 3, 4, cz * 4 + 3, "cobweb")
    for cx, cz in cells[30:44]:
        p.set(cx * 4 + 3, 1, cz * 4 + 1, "soul_lantern")
    # camara oculta: detras de un muro agrietado del borde sur de la camara central
    p.fill(17, 1, 25, 19, 3, 27, "air"); p.fill(18, 1, 24, 18, 2, 24, "cracked_stone_bricks")
    p.set(18, 1, 27, "chest[facing=north]", nbt=loot)
    # pozo de entrada sobre la celda (0,0) y ruina en la superficie
    p.fill(0, 7, 0, 4, 14, 4, "stone_bricks")
    p.fill(2, 1, 1, 2, 14, 1, "ladder[facing=south]")
    p.fill(2, 1, 0, 2, 14, 0, "stone_bricks")
    p.fill(1, 6, 2, 3, 14, 3, "air"); p.fill(2, 6, 1, 2, 14, 1, "ladder[facing=south]")
    p.fill(0, 15, 0, 6, 19, 6, "air"); p.fill(0, 14, 2, 6, 14, 6, "mossy_stone_bricks")
    p.fill(1, 14, 2, 3, 14, 3, "air"); p.fill(2, 14, 1, 2, 14, 1, "ladder[facing=south]")
    for x, z, h in ((0, 0, 4), (6, 0, 2), (0, 6, 3), (6, 6, 5)):
        p.fill(x, 15, z, x, 14 + h, z, "quartz_pillar")
    return p

town("greek", GREEK, False, ["minecraft:plains", "minecraft:meadow", "minecraft:flower_forest"], 27182818)
town("egyptian", EGYPT, True, ["minecraft:desert"], 31415926)
os.makedirs(f"{OWN}/structures/labyrinth", exist_ok=True)
for i in range(4):
    labyrinth(100 + i).save(f"{OWN}/structures/labyrinth/{i}.nbt")
pool("labyrinth", [(f"labyrinth/{i}", 1) for i in range(4)])
structure("labyrinth", ["#minecraft:is_forest", "minecraft:plains", "minecraft:savanna", "minecraft:stony_shore",
                        "wildwood:mediterranean_woodland"] if False else
          ["#minecraft:is_forest", "minecraft:plains", "minecraft:savanna", "minecraft:meadow"],
          "wildwood:labyrinth", 1, -14, "none", 16180339, 36)
e = lambda i, a, b, w: {"type": "minecraft:item", "name": "minecraft:" + i, "weight": w,
                        "functions": [{"function": "minecraft:set_count", "count": {"min": a, "max": b}}]}
dump(f"{OWN}/loot_tables/chests/labyrinth.json", {"type": "minecraft:chest", "pools": [{"rolls": {"min": 4, "max": 7},
    "entries": [e("gold_ingot", 1, 5, 10), e("emerald", 1, 4, 8), e("iron_ingot", 2, 6, 10), e("diamond", 1, 2, 3),
                e("golden_apple", 1, 1, 3), e("saddle", 1, 1, 3), e("book", 1, 3, 5)]}]})
dump(f"{OWN}/loot_tables/entities/minotaur.json", {"type": "minecraft:entity", "pools": [
    {"rolls": 1, "entries": [e("gold_ingot", 3, 8, 1)]}, {"rolls": 1, "entries": [e("leather", 2, 5, 1)]},
    {"rolls": 1, "entries": [e("golden_apple", 1, 1, 1)]}]})
print("ancient ok")
