"""Guaridas de Escila y Caribdis. Uso: python3 tools/generate_sea.py"""
import json, random
from generate_ancient import *

def monster(p, x, y, z, kind):
    p.entities.append((x + .5, y, z + .5, {"id": "wildwood:" + kind, "PersistenceRequired": 1}))

def scylla_lair():
    rng = random.Random(21)
    p = Piece(23, 26, 23)
    rock = ("stone", "stone", "andesite", "cobblestone", "mossy_cobblestone")
    def column(x, z, h):
        for y in range(h):
            p.set(x, y, z, rng.choice(rock))
    for x in range(23):                      # herradura de acantilados, abierta al sur
        for z in range(23):
            d = ((x - 11) ** 2 + (z - 11) ** 2) ** .5
            if 7.5 <= d <= 11 and not (z > 13 and 6 < x < 16):
                column(x, z, rng.randrange(12, 22) if z < 11 else rng.randrange(8, 16))
    for x in range(7, 16):                   # techo de la cueva
        for z in range(1, 6):
            p.set(x, 20, z, rng.choice(rock))
    p.set(11, 1, 5, "chest[facing=south]", nbt={"LootTable": "wildwood:chests/sea_lair"})
    p.set(11, 0, 5, "prismarine_bricks")
    p.set(10, 0, 5, "sea_lantern"); p.set(12, 0, 5, "sea_lantern")
    monster(p, 11, 2, 11, "scylla")
    return p

def charybdis_pit():
    p = Piece(9, 4, 9)
    p.fill(0, 0, 0, 8, 0, 8, "prismarine")
    p.fill(3, 0, 3, 5, 0, 5, "magma_block")  # columnas de burbujas que tiran hacia abajo
    p.set(1, 1, 1, "chest[facing=south,waterlogged=true]", nbt={"LootTable": "wildwood:chests/sea_lair"})
    monster(p, 4, 1, 4, "charybdis")
    return p

for name, piece, biomes, salt, spacing in (
        ("scylla_lair", scylla_lair(), ["minecraft:ocean", "minecraft:cold_ocean", "minecraft:lukewarm_ocean",
                                        "minecraft:stony_shore", "wildwood:pacific_rocky_coast"], 14142135, 36),
        ("charybdis_pit", charybdis_pit(), ["minecraft:deep_ocean", "minecraft:deep_lukewarm_ocean",
                                            "minecraft:deep_cold_ocean"], 17320508, 40)):
    os.makedirs(f"{OWN}/structures/{name}", exist_ok=True)
    piece.save(f"{OWN}/structures/{name}/0.nbt")
    pool(name, [(f"{name}/0", 1)])
    structure(name, biomes, f"wildwood:{name}", 1, 0, "none", salt, spacing)
    path = f"{OWN}/worldgen/structure/{name}.json"
    data = json.load(open(path)); data["project_start_to_heightmap"] = "OCEAN_FLOOR_WG"; dump(path, data)
dump(f"{OWN}/loot_tables/chests/sea_lair.json", {"type": "minecraft:chest", "pools": [{"rolls": {"min": 5, "max": 8},
    "entries": [e("prismarine_crystals", 2, 8, 8), e("gold_ingot", 3, 8, 8), e("diamond", 1, 4, 4),
                e("nautilus_shell", 1, 3, 4), e("heart_of_the_sea", 1, 1, 1)]}]})
