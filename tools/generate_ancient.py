"""Laberinto del Minotauro. Uso: python3 tools/generate_ancient.py
(Grecia y Egipto: generate_greece.py y generate_egypt.py)."""
import random
from generate_villages import *   # reutiliza Piece, pool y dump
from structlib import item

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
