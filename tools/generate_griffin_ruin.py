"""Ruina de montaña con tesoro, guardada por un grifo. Uso: python3 tools/generate_griffin_ruin.py"""
import random
from generate_ancient import *

rng = random.Random(9)
p = Piece(15, 9, 15)
p.fill(1, 0, 1, 13, 0, 13, "stone_bricks")
p.fill(1, 1, 1, 13, 8, 13, "air")
for _ in range(45):
    p.set(rng.randrange(1, 14), 0, rng.randrange(1, 14), rng.choice(("mossy_stone_bricks", "cracked_stone_bricks")))
for x in (2, 6, 8, 12):
    for z in (2, 12):
        p.fill(x, 1, z, x, rng.randrange(2, 7), z, "quartz_pillar")
for x, z in ((2, 7), (12, 7)):
    p.fill(x, 1, z, x, rng.randrange(2, 7), z, "quartz_pillar")
p.fill(5, 1, 5, 9, 1, 9, "hay_block")          # nido
p.fill(6, 1, 6, 8, 1, 8, "air")
p.set(7, 1, 8, "chest[facing=north]", nbt={"LootTable": "wildwood:chests/griffin_ruin"})
p.set(6, 1, 7, "gold_block")
p.set(8, 1, 7, "decorated_pot")
p.entities.append((7.5, 1, 6.5, {"id": "wildwood:griffin", "PersistenceRequired": 1}))
os.makedirs(f"{OWN}/structures/griffin_ruin", exist_ok=True)
p.save(f"{OWN}/structures/griffin_ruin/0.nbt")
pool("griffin_ruin", [("griffin_ruin/0", 1)])
structure("griffin_ruin", ["minecraft:meadow", "minecraft:stony_peaks", "minecraft:windswept_hills",
                           "minecraft:windswept_gravelly_hills", "minecraft:savanna_plateau"],
          "wildwood:griffin_ruin", 1, 0, "beard_thin", 57721566, 28)
dump(f"{OWN}/loot_tables/chests/griffin_ruin.json", {"type": "minecraft:chest", "pools": [{"rolls": {"min": 5, "max": 8},
    "entries": [e("gold_ingot", 3, 8, 10), e("emerald", 2, 6, 8), e("diamond", 1, 3, 4), e("golden_apple", 1, 2, 3),
                e("name_tag", 1, 1, 2)]}]})
