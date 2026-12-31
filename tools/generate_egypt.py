"""Ciudades, aldeas, necrópolis, fortalezas, oasis, embarcaderos y ruinas del Egipto faraónico.
Trazado del Reino Nuevo; las pirámides y mastabas forman necrópolis aparte (tradición del Reino Antiguo).
Uso: python3 tools/generate_egypt.py"""
import math, random
from antiquity import *

W = "wildwood:"
COL, CAP = W + "egyptian_column", W + "egyptian_lotus_capital"
GLYPH, LOTUS, GEOM = W + "egyptian_hieroglyph", W + "egyptian_lotus", W + "egyptian_geometric"
MURAL, OFFER = W + "egyptian_mural", W + "egyptian_mural_offering"
BASKET, AMPHORA, AWNING, MAT = W + "reed_basket", W + "amphora", W + "linen_awning[type=bottom]", W + "palm_mat"
SAND_STAIR = "smooth_sandstone_stairs"

REGIONS = {
    "lower": dict(wall="mud_bricks", ground="grass_block", biomes=["minecraft:swamp"]),
    "upper": dict(wall="mud_bricks", ground="sand", biomes=["minecraft:desert"]),
    "desert": dict(wall="packed_mud", ground="sand", biomes=["minecraft:desert"]),
    "urban": dict(wall="white_terracotta", ground="sand", biomes=["minecraft:desert"]),
}
PATH = "cut_sandstone"


def new(sx, sy, sz, r, ground=None, air=True):
    p = Build(sx, sy, sz, ground or r["ground"], "egyptian", r["name"], air)
    p.r = r
    return p


def column(p, x, z, y0, h):
    p.fill(x, y0, z, x, y0 + h - 2, z, COL)
    p.set(x, y0 + h - 1, z, CAP)


def palm(p, x, y, z, h=6):
    p.fill(x, y, z, x, y + h - 1, z, "jungle_log")
    top, leaf = y + h, "jungle_leaves[persistent=true]"
    p.set(x, top, z, leaf)
    for dx, dz in ((1, 0), (-1, 0), (0, 1), (0, -1)):
        for k in (1, 2):
            p.set(x + dx * k, top, z + dz * k, leaf)
        p.set(x + dx * 3, top - 1, z + dz * 3, leaf)


def ladder(p, x, y1, y2, z, facing):
    for y in range(y1, y2 + 1):
        p.set(x, y, z, f"ladder[facing={facing}]")


def block_house(p, x1, z1, x2, z2, h, wall, doorx):
    """Volumen de adobe con azotea y pretil; puerta baja al norte y ventanas altas pequeñas."""
    p.fill(x1, 0, z1, x2, 0, z2, "packed_mud")
    p.shell(x1, 1, z1, x2, h, z2, wall); p.fill(x1 + 1, 1, z1 + 1, x2 - 1, h - 1, z2 - 1, "air")
    p.ring(x1, h + 1, z1, x2, z2, wall)
    p.fill(doorx, 1, z1, doorx, 2, z1, "air")
    p.set(doorx, 3, z1, GEOM)
    for x in (x1 + 1, x2 - 1):
        p.set(x, h - 1, z1, "oak_fence[east=true,west=true]"); p.set(x, h - 1, z2, "oak_fence[east=true,west=true]")


# ---------------------------------------------------------------- viviendas y talleres
def house_poor(r, role="farmer"):
    p = new(9, 9, 10, r)
    block_house(p, 1, 3, 7, 8, 4, r["wall"], 4)
    p.fill(1, 0, 1, 7, 0, 2, "sand"); p.fill(4, 0, 0, 4, 0, 2, PATH)
    ladder(p, 6, 1, 4, 7, "north")
    p.set(2, 1, 7, MAT); p.bed(2, 1, 5); p.set(3, 1, 7, BASKET); p.set(4, 1, 7, AMPHORA)
    p.set(5, 1, 7, "candle[candles=2,lit=true]")
    p.chest(6, 1, 4, "egyptian_house", "west")
    p.set(1, 1, 1, "furnace[facing=north]"); p.set(7, 1, 1, AMPHORA)
    p.set(2, 5, 6, BASKET); p.set(3, 5, 6, MAT)
    p.person(4, 1, 5, role, work=(6, 1, 5))
    p.entry(4, PATH)
    return p


def house(r, role="citizen", role2="weaver"):
    """Casa de artesanos: patio con horno, sala central y dormitorio; escalera a la azotea con toldo."""
    p = new(13, 10, 15, r)
    p.fill(1, 0, 1, 11, 0, 13, "sand")
    for x in (1, 11):
        p.fill(x, 1, 1, x, 3, 5, r["wall"])
    p.fill(1, 1, 1, 11, 3, 1, r["wall"]); p.fill(6, 1, 1, 6, 2, 1, "air"); p.set(6, 3, 1, GEOM)
    block_house(p, 1, 6, 11, 13, 4, r["wall"], 6)
    p.fill(1, 1, 10, 11, 3, 10, r["wall"]); p.fill(6, 1, 10, 6, 2, 10, "air")
    p.set(2, 1, 2, "furnace[facing=south]"); p.set(3, 1, 2, "smoker[facing=south]"); p.set(4, 1, 2, AMPHORA)
    p.set(9, 1, 2, "water_cauldron[level=3]"); p.set(10, 1, 3, BASKET)
    for k in range(4):                                           # escalera exterior
        p.stair(10, k + 1, 2 + k, "mud_brick_stairs", "south")
        p.fill(10, 1, 2 + k, 10, k, 2 + k, "mud_bricks") if k else None
    p.fill(10, 5, 6, 10, 6, 6, "air")
    p.set(2, 1, 9, "loom[facing=east]"); p.set(3, 1, 9, "white_wool")
    for x in (4, 5, 7, 8):
        p.set(x, 1, 8, MAT)
    p.set(10, 1, 7, AMPHORA); p.set(10, 1, 8, BASKET); p.stair(2, 1, 7, "jungle_stairs", "west")
    p.set(2, 3, 8, MURAL); p.set(1, 2, 8, MURAL); p.set(11, 2, 8, OFFER)
    p.bed(2, 1, 11); p.bed(10, 1, 11); p.chest(6, 1, 12, "egyptian_house")
    p.set(4, 1, 12, "candle[candles=2,lit=true]"); p.set(8, 1, 12, "candle[candles=2,lit=true]")
    for x in (3, 7):
        for z in (8, 11):
            p.fill(x, 5, z, x, 6, z, "oak_fence")
    p.fill(3, 7, 8, 7, 7, 11, AWNING)
    p.set(4, 5, 10, BASKET); p.set(5, 5, 10, BASKET)
    p.person(4, 1, 3, role, work=(5, 1, 2))
    p.person(4, 1, 8, role2, work=(3, 1, 7))
    p.animal(8, 1, 4, "cat")
    p.entry(6, PATH)
    return p


def villa(r):
    """Residencia de un alto funcionario: muro, jardín con estanque y sala de columnas."""
    p = new(21, 12, 23, r)
    wall = "white_terracotta" if r["name"] != "urban" else "smooth_sandstone"
    p.fill(1, 0, 1, 19, 0, 21, "grass_block")
    p.shell(1, 1, 1, 19, 3, 21, r["wall"]); p.fill(2, 1, 2, 18, 3, 20, "air")
    p.fill(9, 1, 1, 11, 3, 1, "air"); p.fill(10, 0, 0, 10, 0, 11, PATH)
    for x in (8, 12):
        p.fill(x, 1, 1, x, 4, 1, "smooth_sandstone"); p.set(x, 5, 1, GEOM)
    p.fill(3, 0, 4, 7, 0, 8, "water"); p.set(4, 1, 5, "lily_pad"); p.set(6, 1, 7, "lily_pad")
    palm(p, 15, 1, 5); p.set(3, 1, 10, "blue_orchid"); p.set(4, 1, 10, "blue_orchid")
    block_house(p, 3, 12, 17, 20, 6, wall, 10)
    p.fill(9, 1, 12, 11, 3, 12, "air")
    p.ring(3, 6, 12, 17, 20, LOTUS)
    for x in (7, 13):
        for z in (14, 18):
            column(p, x, z, 1, 5)
        p.fill(x, 1, 13, x, 5, 13, "air")
    p.fill(8, 0, 14, 12, 0, 18, "smooth_sandstone")
    p.stair(10, 1, 18, "quartz_stairs", "south")
    for x in (8, 9, 11, 12):
        p.set(x, 3, 20, MURAL); p.set(x, 2, 20, OFFER)
    p.fill(5, 1, 13, 5, 3, 19, wall); p.fill(15, 1, 13, 15, 3, 19, wall)
    p.fill(5, 1, 16, 5, 2, 16, "air"); p.fill(15, 1, 16, 15, 2, 16, "air")
    p.bed(4, 1, 17); p.chest(4, 1, 13, "egyptian_rich", "east"); p.set(4, 1, 15, AMPHORA)
    p.set(16, 1, 19, "bookshelf"); p.set(16, 1, 18, BASKET); p.chest(16, 1, 13, "egyptian_house", "west")
    p.person(16, 1, 15, "scholar", work=(16, 1, 17))
    p.person(10, 1, 15, "merchant", work=(8, 1, 19), level=2)
    p.person(6, 1, 10, "child"); p.animal(12, 1, 8, "cat")
    p.entry(10, PATH)
    return p


def workshop(r, role, kind):
    """Taller bajo toldo de lino con almacén de adobe."""
    p = new(11, 8, 11, r)
    p.fill(1, 0, 1, 9, 0, 9, "packed_mud")
    block_house(p, 1, 6, 9, 9, 4, r["wall"], 5)
    for x in (1, 5, 9):
        p.fill(x, 1, 2, x, 3, 2, "stripped_jungle_log")
    p.fill(1, 4, 2, 9, 4, 5, AWNING)
    stock = {"potter": (AMPHORA, "decorated_pot", "furnace[facing=north]", "clay"),
             "weaver": ("white_wool", "white_wool", "blue_wool", BASKET),
             "smith": ("anvil[facing=east]", "furnace[facing=north]", "water_cauldron[level=3]", "cut_copper_slab"),
             "carpenter": ("jungle_planks", "stripped_jungle_log[axis=x]", "crafting_table", BASKET),
             "mason": ("chiseled_sandstone", "cut_sandstone", "sandstone_slab", "red_sandstone"),
             "brewer": (AMPHORA, "cauldron", "barrel[facing=up]", "hay_block[axis=y]"),
             "jeweller": ("lapis_block", "gold_block", "smooth_stone_slab", BASKET)}[kind]
    for x, z, b in zip((2, 3, 7, 8), (4, 3, 3, 4), stock):
        p.set(x, 1, z, b)
    p.set(2, 1, 8, AMPHORA); p.set(8, 1, 8, BASKET); p.bed(3, 1, 7); p.chest(6, 1, 8, "egyptian_house")
    p.set(5, 2, 9, MURAL)
    p.person(5, 1, 4, role, work=(6, 1, 4))
    p.entry(5, PATH)
    return p


def farm(r):
    """Campos de regadío en retícula, con canales y shaduf."""
    p = new(17, 7, 17, r)
    p.fill(1, 0, 1, 15, 0, 15, "packed_mud")
    for x in range(2, 15):
        for z in range(3, 15):
            if x % 4 == 1 or z in (8,):
                p.set(x, 0, z, "water")
            elif x != 8:
                p.set(x, 0, z, "farmland[moisture=7]"); p.set(x, 1, z, "wheat[age=5]")
    p.fill(8, 0, 1, 8, 0, 14, "packed_mud")
    p.fill(15, 1, 8, 15, 3, 8, "oak_fence"); p.fill(12, 3, 8, 15, 3, 8, "oak_fence"); p.set(12, 2, 8, "cauldron")
    for x in (2, 4, 14):
        p.set(x, 1, 2, "sugar_cane") if False else p.set(x, 1, 2, BASKET)
    p.set(8, 1, 14, "hay_block[axis=y]")
    p.person(8, 1, 5, "farmer", work=(10, 1, 2)); p.person(8, 1, 11, "farmer", work=(6, 1, 2))
    p.entry(8, PATH)
    return p


# ---------------------------------------------------------------- edificios públicos
def granary(r):
    """Graneros estatales: silos abovedados de adobe, almacén y contable."""
    p = new(23, 12, 19, r)
    p.fill(1, 0, 1, 21, 0, 17, "packed_mud")
    p.fill(11, 0, 0, 11, 0, 11, PATH)
    for cx, cz in ((4, 4), (4, 10), (18, 4), (18, 10)):
        for x in range(cx - 3, cx + 4):
            for z in range(cz - 3, cz + 4):
                d = math.hypot(x - cx, z - cz)
                for y in range(1, 9):
                    rad = 2.9 if y <= 5 else (2.3, 1.7, 0.8)[y - 6]
                    if d <= rad:
                        inside = d <= rad - 1 and y <= 6
                        p.set(x, y, z, "hay_block[axis=y]" if inside and y <= 3 else "air" if inside else r["wall"])
        p.fill(cx, 1, cz - 2, cx, 2, cz - 2, "air"); p.set(cx, 1, cz - 3, "jungle_trapdoor[half=bottom,open=true,facing=north]")
    block_house(p, 7, 12, 15, 17, 4, r["wall"], 11)
    for x in (8, 9, 13, 14):
        p.set(x, 1, 16, "barrel[facing=up]"); p.set(x, 2, 16, "barrel[facing=up]")
    p.chest(11, 1, 16, "egyptian_house")
    p.person(10, 1, 14, "scholar", work=(9, 1, 14))
    p.person(12, 1, 8, "farmer", work=(12, 1, 6))
    p.animal(9, 1, 6, "cat")
    p.entry(11, PATH)
    return p


def market(r):
    """Mercado: calle central y puestos bajo toldos de lino."""
    p = new(23, 7, 21, r)
    p.fill(1, 0, 1, 21, 0, 19, "sandstone"); p.fill(11, 0, 0, 11, 0, 19, PATH)
    stalls = [(2, 2, "merchant", AMPHORA), (14, 2, "cook", "hay_block[axis=y]"), (2, 8, "fisher", BASKET),
              (14, 8, "weaver", "white_wool"), (2, 14, "tanner", "brown_wool"), (14, 14, "merchant", "decorated_pot")]
    for x0, z0, role, good in stalls:
        for x in (x0, x0 + 6):
            for z in (z0, z0 + 4):
                column(p, x, z, 1, 3)
        p.fill(x0, 4, z0, x0 + 6, 4, z0 + 4, AWNING)
        p.fill(x0 + 2, 1, z0 + 1, x0 + 4, 1, z0 + 1, MAT)
        for k in (1, 3, 5):
            p.set(x0 + k, 1, z0 + 3, good if k != 3 else BASKET)
        p.person(x0 + 3, 1, z0 + 2, role, work=(x0 + 5, 1, z0 + 1))
    p.entry(11, PATH)
    return p


def pylon(p, x1, x2, z, h):
    """Torre de pilono en talud, con relieves."""
    for y in range(1, h + 1):
        inset = (y - 1) // 4
        p.fill(x1 + inset, y, z + min(inset, 1), x2 - inset, y, z + 4 - min(inset, 1), "cut_sandstone")
    for x in range(x1 + 2, x2 - 1, 2):
        p.set(x, 3, z, OFFER); p.set(x, 4, z, MURAL)
        p.set(x, 6, z + 1, GLYPH); p.set(x, 7, z + 1, GLYPH)
    inset = (h - 1) // 4
    p.fill(x1 + inset - 1, h + 1, z, x2 - inset + 1, h + 1, z + 4, "smooth_sandstone")
    p.fill(x1 + inset, h, z + min(inset, 1), x2 - inset, h, z + min(inset, 1), GEOM)


def great_temple(r):
    """Pilono, patio porticado, sala hipóstila y santuario: el espacio se cierra y oscurece hacia el fondo."""
    p = new(31, 20, 45, r, "sandstone")
    m = 15
    p.fill(m, 0, 0, m, 0, 40, "smooth_sandstone")
    pylon(p, 2, 12, 3, 15); pylon(p, 18, 28, 3, 15)
    p.fill(13, 8, 4, 17, 10, 6, "cut_sandstone"); p.fill(13, 9, 4, 17, 9, 4, LOTUS)
    for x in (10, 20):                                           # mástiles con banderas
        p.fill(x, 1, 1, x, 17, 1, "oak_fence"); p.fill(x, 15, 2, x, 17, 2, "red_wool")
    for x in (3, 27):                                            # muros del recinto
        p.fill(x, 1, 8, x, 8, 43, "sandstone"); p.fill(x, 4, 8, x, 4, 43, GLYPH); p.fill(x, 9, 8, x, 9, 43, GEOM)
    p.fill(3, 1, 43, 27, 8, 43, "sandstone"); p.fill(3, 4, 43, 27, 4, 43, GLYPH); p.fill(3, 9, 43, 27, 9, 43, GEOM)
    for z in range(10, 19, 4):                                   # patio
        for x in (6, 24):
            column(p, x, z, 1, 7)
    p.fill(4, 8, 8, 7, 8, 19, "smooth_sandstone"); p.fill(23, 8, 8, 26, 8, 19, "smooth_sandstone")
    p.set(m, 1, 14, "smooth_sandstone"); p.set(m, 2, 14, "campfire[lit=true]")
    p.fill(3, 1, 20, 27, 8, 20, "sandstone"); p.fill(13, 1, 20, 17, 6, 20, "air"); p.fill(12, 7, 20, 18, 7, 20, LOTUS)
    for z in range(23, 33, 3):                                   # hipóstila: nave central más alta
        for x in (6, 9, 21, 24):
            column(p, x, z, 1, 7)
        for x in (12, 18):
            column(p, x, z, 1, 10)
    p.fill(4, 8, 21, 26, 8, 33, "smooth_sandstone")
    p.fill(12, 8, 21, 18, 10, 33, "air")
    for x in (11, 19):
        p.fill(x, 9, 21, x, 10, 33, "cut_sandstone")
        for z in range(22, 33, 2):
            p.set(x, 9, z, "oak_fence[north=true,south=true]")    # claristorio
    p.fill(11, 11, 21, 19, 11, 33, "smooth_sandstone"); p.fill(12, 8, 21, 12, 8, 21, "air")
    for x in (7, 9, 21, 23):
        p.set(x, 2, 21, MURAL); p.set(x, 3, 21, MURAL)
    p.fill(3, 1, 34, 27, 8, 34, "sandstone"); p.fill(14, 1, 34, 16, 4, 34, "air")
    p.fill(4, 8, 34, 26, 8, 43, "smooth_sandstone")
    p.fill(10, 1, 35, 10, 7, 42, "sandstone"); p.fill(20, 1, 35, 20, 7, 42, "sandstone")
    for z in range(36, 42, 2):
        p.set(10, 2, z, MURAL); p.set(10, 3, z, OFFER); p.set(20, 2, z, MURAL); p.set(20, 3, z, OFFER)
    p.fill(13, 1, 40, 17, 1, 42, "polished_granite"); p.fill(14, 2, 41, 16, 4, 42, "polished_granite")
    p.fill(15, 2, 41, 15, 3, 41, "air"); p.set(15, 2, 41, "gold_block"); p.set(15, 3, 41, "lightning_rod[facing=up]")
    p.set(14, 2, 40, "candle[candles=4,lit=true]"); p.set(16, 2, 40, "candle[candles=4,lit=true]")
    p.chest(12, 1, 42, "egyptian_temple"); p.chest(18, 1, 42, "egyptian_temple")
    p.set(6, 1, 39, AMPHORA); p.set(24, 1, 39, BASKET)
    p.person(m, 1, 38, "priest", work=(13, 1, 37), level=3)
    p.person(m - 2, 1, 26, "priest", work=(8, 1, 27), level=2)
    p.person(7, 1, 12, "scholar", work=(5, 1, 12))
    p.entry(m, PATH)
    return p


def palace(r):
    """Palacio y administración: patio, sala de audiencias con trono y archivo de escribas."""
    p = new(29, 14, 33, r, "sandstone")
    m = 14
    p.shell(1, 1, 2, 27, 5, 31, "smooth_sandstone"); p.fill(2, 1, 3, 26, 5, 30, "air")
    p.ring(1, 5, 2, 27, 31, GEOM)
    for x1, x2 in ((8, 12), (16, 20)):
        p.fill(x1, 1, 2, x2, 7, 4, "cut_sandstone"); p.fill(x1, 8, 2, x2, 8, 4, LOTUS)
    p.fill(13, 1, 2, 15, 4, 2, "air"); p.fill(m, 0, 0, m, 0, 26, "smooth_sandstone")
    for x0 in (4, 19):                                           # jardines
        p.fill(x0, 0, 7, x0 + 5, 0, 12, "grass_block"); p.fill(x0 + 1, 0, 8, x0 + 4, 0, 11, "water")
    palm(p, 4, 1, 13); palm(p, 24, 1, 13)
    p.shell(5, 1, 17, 23, 9, 30, "white_terracotta"); p.fill(6, 1, 18, 22, 8, 29, "air")
    p.ring(5, 9, 17, 23, 30, LOTUS); p.fill(12, 1, 17, 16, 5, 17, "air")
    p.fill(6, 0, 18, 22, 0, 29, "smooth_sandstone"); p.fill(13, 1, 18, 15, 1, 25, "red_carpet")
    for z in (20, 23, 26):
        for x in (9, 19):
            column(p, x, z, 1, 8)
    p.fill(11, 1, 27, 17, 1, 29, "polished_granite")
    p.stair(14, 2, 28, "quartz_stairs", "south"); p.set(13, 2, 28, "gold_block"); p.set(15, 2, 28, "gold_block")
    for x in range(8, 21):
        p.set(x, 4, 30, MURAL if x % 2 else OFFER); p.set(x, 5, 30, GLYPH)
    for x in (11, 17):
        p.set(x, 2, 28, "campfire[lit=true]")
    for z in range(19, 29, 3):                                   # archivo
        p.set(2, 1, z, "bookshelf"); p.set(2, 2, z, "bookshelf")
    p.set(3, 1, 20, "lectern[facing=east]"); p.set(3, 1, 23, "lectern[facing=east]")
    p.bed(25, 1, 26, color="blue"); p.bed(25, 1, 22, color="blue"); p.chest(25, 1, 29, "egyptian_rich", "west")
    p.chest(12, 2, 29, "egyptian_rich"); p.set(25, 1, 19, AMPHORA); p.set(25, 1, 20, BASKET)
    p.person(m, 1, 24, "merchant", work=(17, 1, 27), level=4)
    p.person(3, 1, 21, "scholar", level=2); p.person(3, 1, 24, "scholar")
    for x in (12, 16):
        p.person(x, 1, 5, "soldier", work=(x, 1, 7), level=2)
    p.entry(m, PATH)
    return p


def obelisk(p, x, z, h=13):
    p.fill(x - 1, 1, z - 1, x + 1, 1, z + 1, "polished_granite")
    p.fill(x, 2, z, x, h, z, "polished_granite")
    for y in range(3, h, 3):
        p.set(x, y, z, "chiseled_sandstone")
    p.set(x, h + 1, z, "gold_block")


def sphinx(p, x, z, facing="west"):
    """Esfinge pequeña de arenisca sobre pedestal."""
    p.set(x, 1, z, "cut_sandstone"); p.set(x + 1, 1, z, "cut_sandstone")
    head, body = (x, x + 1) if facing == "west" else (x + 1, x)
    p.set(head, 2, z, "chiseled_sandstone")
    p.set(body, 2, z, "smooth_sandstone_slab")


def colossus(p, x, z):
    """Coloso sedente del faraón con tocado nemes."""
    p.fill(x - 1, 1, z, x + 1, 1, z + 2, "smooth_sandstone")
    p.fill(x - 1, 2, z + 1, x + 1, 3, z + 2, "sandstone")
    p.fill(x - 1, 2, z, x - 1, 2, z, "cut_sandstone"); p.set(x + 1, 2, z, "cut_sandstone")
    p.fill(x, 4, z + 2, x, 5, z + 2, "sandstone")
    p.set(x - 1, 5, z + 2, "smooth_sandstone"); p.set(x + 1, 5, z + 2, "smooth_sandstone")
    p.set(x, 6, z + 2, "chiseled_sandstone")
    for dx in (-1, 1):
        p.set(x + dx, 6, z + 2, "blue_terracotta")
    p.set(x, 7, z + 2, "gold_block")


def forecourt(r, pools):
    n, m = 29, 14
    p = new(n, 17, n, r, "sandstone")
    p.fill(m, 0, 0, m, 0, n - 1, "smooth_sandstone"); p.fill(0, 0, m, n - 1, 0, m, "smooth_sandstone")
    p.ring(4, 0, 4, 24, 24, PATH)
    obelisk(p, 10, 8); obelisk(p, 18, 8)
    colossus(p, 8, 20); colossus(p, 20, 20)
    for x, z in ((3, 3), (25, 3), (3, 25), (25, 25)):
        palm(p, x, 1, z)
    p.set(17, 1, 17, "bell[attachment=floor,facing=north]")
    p.person(12, 1, 12, "citizen"); p.person(16, 1, 18, "merchant", work=(17, 1, 19)); p.person(11, 1, 17, "child")
    for x, z in ((13, 3), (15, 3)):
        p.person(x, 1, z, "soldier", work=(x + (1 if x > m else -1), 1, z))
    plaza_exits(p, m, n, pools, "smooth_sandstone")
    return p


def village_shrine(r, lane):
    p = new(15, 9, 15, r)
    p.fill(1, 0, 1, 13, 0, 13, "sandstone")
    p.fill(5, 1, 5, 9, 1, 9, "cut_sandstone"); p.fill(6, 1, 6, 8, 1, 8, "water")
    for x, z in ((3, 3), (11, 3)):
        column(p, x, z, 1, 4)
    palm(p, 3, 1, 11)
    p.set(11, 1, 11, "chiseled_sandstone"); p.set(11, 2, 11, "candle[candles=3,lit=true]")
    p.set(11, 1, 9, "bell[attachment=floor,facing=north]")
    p.person(4, 1, 7, "priest", work=(4, 1, 8)); p.person(10, 1, 7, "citizen")
    plaza_exits(p, 7, 15, (lane,) * 4, PATH)
    return p


def sphinxes(p, length):
    for x in (1, 7, 13, 19):
        sphinx(p, x, 0); sphinx(p, x, 4)


# ---------------------------------------------------------------- yacimientos especiales
def pyramid(p, x0, z0, n):
    """Pirámide de revestimiento liso con corredor desde el norte y cámara funeraria."""
    h = (n + 1) // 2
    for i in range(h):
        p.fill(x0 + i, 1 + i, z0 + i, x0 + n - 1 - i, 1 + i, z0 + n - 1 - i, "sandstone")
        p.ring(x0 + i, 1 + i, z0 + i, x0 + n - 1 - i, z0 + n - 1 - i, "smooth_sandstone")
    p.set(x0 + h - 1, h, z0 + h - 1, "gold_block")
    m = x0 + n // 2
    cz = z0 + n // 2
    p.fill(m, 1, z0, m, 2, cz - 4, "air")
    p.fill(m - 3, 1, cz - 3, m + 3, 4, cz + 3, "air")
    p.fill(m - 3, 0, cz - 3, m + 3, 0, cz + 3, "polished_granite")
    for x in range(m - 3, m + 4):
        p.set(x, 2, cz + 4, GLYPH); p.set(x, 3, cz + 4, MURAL if x % 2 else OFFER)
    p.fill(m - 1, 1, cz, m + 1, 1, cz + 1, "polished_granite"); p.fill(m - 1, 2, cz, m + 1, 2, cz + 1, "cut_red_sandstone_slab")
    p.chest(m - 3, 1, cz + 3, "egyptian_tomb", "east"); p.chest(m + 3, 1, cz + 3, "egyptian_tomb", "west")
    p.set(m - 3, 1, cz - 3, "decorated_pot"); p.set(m + 3, 1, cz - 3, "decorated_pot")


def mastaba(r, long=13):
    """Tumba de banco en talud, capilla de ofrendas con falsa puerta y pozo."""
    p = new(11, 8, long + 2, r, "sand")
    for y in range(1, 6):
        i = (y - 1) // 2
        p.fill(1 + i, y, 1 + i, 9 - i, y, long - i, "cut_sandstone")
    p.fill(3, 1, 1, 7, 3, 5, "air"); p.fill(5, 1, 0, 5, 2, 1, "air")
    p.fill(4, 1, 6, 6, 3, 6, "polished_granite"); p.fill(5, 1, 6, 5, 2, 6, "chiseled_sandstone")
    for z in (2, 3, 4):
        p.set(2, 2, z, MURAL); p.set(8, 2, z, OFFER)
    p.set(4, 1, 5, "candle[candles=2,lit=true]"); p.set(6, 1, 5, AMPHORA)
    p.fill(5, 1, long - 4, 5, 5, long - 4, "air")
    p.fill(4, 0, long - 5, 6, 0, long - 3, "polished_granite")
    p.chest(5, 1, long - 3, "egyptian_tomb")
    p.set(5, 1, long - 3, "chest[facing=north]", nbt={"LootTable": "wildwood:chests/egyptian_tomb"})
    return p


def necropolis(r):
    p = new(47, 20, 47, r, "sand", air=False)
    p.fill(0, 1, 0, 46, 19, 46, "air")
    pyramid(p, 8, 14, 31)
    p.fill(23, 0, 0, 23, 0, 14, PATH)
    tomb = mastaba(r)
    p.paste(tomb, 0, 0, 0); p.paste(tomb, 36, 0, 0)
    for z in (4, 8, 12):
        sphinx(p, 19, z, "east"); sphinx(p, 26, z, "west")
    for x in (19, 27):
        p.fill(x, 1, 13, x, 4, 13, COL); p.set(x, 5, 13, CAP)
    p.person(21, 1, 8, "priest", work=(20, 1, 6), level=2)
    return p


def fortress(r):
    p = new(35, 14, 35, r, "sand")
    p.fill(1, 0, 1, 33, 0, 33, "packed_mud")
    p.shell(2, 1, 2, 32, 7, 32, "mud_bricks"); p.fill(4, 1, 4, 30, 7, 30, "air")
    for a in (3, 31):
        p.fill(a, 1, 3, a, 7, 31, "mud_bricks"); p.fill(3, 1, a, 31, 7, a, "mud_bricks")
    for k in range(2, 33, 2):                                   # almenas redondeadas
        for x, z in ((k, 2), (k, 32), (2, k), (32, k)):
            p.set(x, 8, z, "mud_brick_slab")
    for x0, z0 in ((0, 0), (30, 0), (0, 30), (30, 30)):         # bastiones
        p.fill(x0, 1, z0, x0 + 4, 10, z0 + 4, "mud_bricks"); p.ring(x0, 11, z0, x0 + 4, z0 + 4, "mud_brick_wall")
        p.set(x0 + 2, 11, z0 + 2, "campfire[lit=true]")
    p.fill(15, 1, 2, 19, 4, 3, "air"); p.fill(17, 0, 0, 17, 0, 20, PATH)
    for x in (13, 21):
        p.fill(x - 1, 1, 0, x + 1, 10, 3, "cut_sandstone"); p.fill(x - 1, 10, 0, x + 1, 10, 0, GEOM)
    ladder(p, 4, 1, 7, 16, "east")
    for x0 in (6, 21):                                          # cuarteles
        block_house(p, x0, 8, x0 + 8, 18, 4, r["wall"], x0 + 4)
        for z in (11, 14):
            p.bed(x0 + 1, 1, z, "east"); p.bed(x0 + 6, 1, z, "east")
        p.chest(x0 + 4, 1, 17, "egyptian_fort")
    block_house(p, 10, 22, 24, 29, 5, r["wall"], 17)
    for x in range(11, 24, 2):
        p.set(x, 1, 28, "barrel[facing=up]"); p.set(x, 2, 28, AMPHORA)
    p.person(10, 1, 13, "soldier", work=(10, 1, 16), level=2)
    p.person(25, 1, 13, "archer", work=(25, 1, 16), level=2)
    p.person(15, 1, 6, "soldier", work=(13, 1, 6)); p.person(19, 1, 6, "archer", work=(21, 1, 6))
    p.person(17, 1, 25, "scholar", work=(15, 1, 25))
    p.person(27, 1, 24, "armorer", work=(28, 1, 24))
    return p


def oasis(r):
    """Laguna con palmeral, huertos y puesto de caravanas."""
    p = new(41, 14, 41, r, "sand", air=False)
    p.fill(0, 1, 0, 40, 13, 40, "air")
    p.fill(0, 0, 0, 40, 0, 40, "sand")
    rng = random.Random(3)
    for x in range(41):
        for z in range(41):
            d = math.hypot((x - 20) / 1.2, z - 22) + rng.random()
            if d < 7:
                p.set(x, 0, z, "water")
            elif d < 11:
                p.set(x, 0, z, "grass_block")
                if rng.random() < 0.18:
                    p.set(x, 1, z, rng.choice(("grass", "fern", "blue_orchid")))
    for x, z in ((12, 16), (27, 15), (31, 24), (13, 30), (25, 32), (9, 23), (20, 33)):
        palm(p, x, 1, z, rng.randrange(5, 8))
    tent_house = house_poor(r, "merchant")
    p.paste(tent_house, 2, 0, 1); p.paste(house_poor(r, "farmer"), 30, 0, 1)
    for x in (16, 24):
        for z in (4, 8):
            column(p, x, z, 1, 3)
    p.fill(16, 4, 4, 24, 4, 8, AWNING)
    for x in (17, 19, 21, 23):
        p.set(x, 1, 7, AMPHORA if x % 4 == 1 else BASKET)
    p.person(20, 1, 6, "merchant", work=(21, 1, 5), level=3)
    p.animal(14, 1, 9, "donkey"); p.animal(27, 1, 9, "donkey")
    return p


def landing(r):
    """Embarcadero del Nilo: muelle sobre pilotes, almacén y barca de papiro. La cubierta está en y=5."""
    p = new(19, 14, 25, r, None, air=False)
    d = 5
    for x in (2, 9, 16):
        for z in (1, 7, 13):
            p.fill(x, 0, z, x, d - 1, z, "stripped_jungle_log")
    p.fill(1, d, 0, 17, d, 14, "jungle_planks")
    p.fill(1, d + 1, 0, 17, 13, 14, "air")
    p.fill(8, d, 15, 10, d, 23, "jungle_planks")
    for z in (18, 22):
        p.fill(8, 0, z, 8, d - 1, z, "stripped_jungle_log"); p.fill(10, 0, z, 10, d - 1, z, "stripped_jungle_log")
    block_house(p, 2, 2, 8, 9, 4, r["wall"], 5) if False else None
    p.shell(2, d + 1, 2, 8, d + 4, 9, "mud_bricks"); p.fill(3, d + 1, 3, 7, d + 3, 8, "air")
    p.fill(5, d + 1, 9, 5, d + 2, 9, "air"); p.ring(2, d + 5, 2, 8, 9, "mud_bricks")
    for x in (3, 4, 6, 7):
        p.set(x, d + 1, 3, "barrel[facing=up]"); p.set(x, d + 2, 3, AMPHORA)
    p.bed(3, d + 1, 6); p.chest(7, d + 1, 6, "egyptian_house", "west")
    for x in (11, 15):
        for z in (3, 8):
            column(p, x, z, d + 1, 3)
    p.fill(11, d + 4, 3, 15, d + 4, 8, AWNING)
    for x in (12, 13, 14):
        p.set(x, d + 1, 7, BASKET)
    for z in range(16, 24):                                     # barca
        p.set(12, d - 1, z, "hay_block[axis=z]"); p.set(14, d - 1, z, "hay_block[axis=z]")
        p.set(13, d - 1, z, "jungle_slab[type=top]")
    p.set(13, d, 15, "hay_block[axis=z]"); p.set(13, d, 24, "hay_block[axis=z]")
    p.person(13, d + 1, 5, "merchant", work=(12, d + 1, 4), level=2)
    p.person(9, d + 1, 12, "fisher", work=(10, d + 1, 12))
    return p


# ---------------------------------------------------------------- ensamblado
def town_pieces(r):
    houses = {
        "house_poor": (house_poor(r), 4, 6), "house": (house(r), 4, 2), "villa": (villa(r), 1, 0),
        "potter": (workshop(r, "mason", "potter"), 2, 1), "weaver": (workshop(r, "weaver", "weaver"), 2, 1),
        "carpenter": (workshop(r, "archer", "carpenter"), 1, 1), "smith": (workshop(r, "smith", "smith"), 1, 0),
        "armorer": (workshop(r, "armorer", "smith"), 1, 0), "mason": (workshop(r, "mason", "mason"), 1, 0),
        "brewer": (workshop(r, "cook", "brewer"), 1, 1), "tanner": (workshop(r, "tanner", "brewer"), 1, 0),
        "jeweller": (workshop(r, "smith", "jeweller"), 1, 0), "farm": (farm(r), 2, 5),
    }
    singular = {"temple": great_temple(r), "palace": palace(r), "market": market(r), "granary": granary(r)}
    return houses, singular


def build_region(name, cfg):
    r = dict(cfg, name=name)
    pre = f"egyptian/{name}"
    houses, singular = town_pieces(r)
    for n, (piece, _, _) in houses.items():
        save(f"{pre}/{n}", piece)
    for n, piece in singular.items():
        save(f"{pre}/{n}", piece)
        pool(f"{pre}/{n}", [(f"{pre}/{n}", 1)])
    pool(f"{pre}/houses", [(f"{pre}/{n}", w) for n, (_, w, _) in houses.items() if w])
    pool(f"{pre}/village_houses", [(f"{pre}/{n}", w) for n, (_, _, w) in houses.items() if w])
    h, lanes = f"wildwood:{pre}/houses", f"wildwood:{pre}/lanes"
    ways = {"sacred": "temple", "royal": "palace", "market": "market", "store": "granary"}
    for way, building in ways.items():
        save(f"{pre}/way_{way}", street(PATH, 23, [(5, "north", h), (11, "south", h), (4, "south", lanes),
                                                   (12, "north", lanes)], f"wildwood:{pre}/{building}",
                                        sphinxes if way == "sacred" else None))
        pool(f"{pre}/way_{way}", [(f"{pre}/way_{way}", 1)], "terrain_matching")
    # barrio obrero apretado, como en los poblados de artesanos
    save(f"{pre}/lane", street(PATH, 17, [(x, s, h) for x in (3, 8, 13) for s in ("north", "south")]))
    pool(f"{pre}/lanes", [(f"{pre}/lane", 1)], "terrain_matching")
    save(f"{pre}/forecourt", forecourt(r, [f"wildwood:{pre}/way_{w}" for w in ways]))
    pool(f"{pre}/forecourt", [(f"{pre}/forecourt", 1)])
    vh = f"wildwood:{pre}/village_houses"
    save(f"{pre}/village_lane", street(PATH, 17, [(4, "north", vh), (4, "south", vh), (12, "north", vh), (12, "south", vh)]))
    pool(f"{pre}/village_lane", [(f"{pre}/village_lane", 1)], "terrain_matching")
    save(f"{pre}/village_shrine", village_shrine(r, f"wildwood:{pre}/village_lane"))
    pool(f"{pre}/village_shrine", [(f"{pre}/village_shrine", 1)])
    structure(f"egyptian_{name}", f"{pre}/forecourt", r["biomes"])
    structure(f"egyptian_{name}_village", f"{pre}/village_shrine", r["biomes"], size=3, distance=80)


SWAPS = {"mud_bricks": "packed_mud", "packed_mud": "coarse_dirt", "cut_sandstone": "sandstone",
         "smooth_sandstone": "sandstone", "polished_granite": "granite", "white_terracotta": "mud_bricks"}
DEBRIS = ("sandstone_slab", "sand", "dead_bush", "mud_brick_slab")


def build_ruins():
    r = dict(REGIONS["upper"], name="upper")
    pre = "egyptian/ruins"
    pieces = {"house": (house(r), 3), "house_poor": (house_poor(r), 3), "mastaba": (mastaba(r), 2),
              "temple": (great_temple(r), 1), "granary": (granary(r), 1)}
    for i, (n, (piece, _)) in enumerate(pieces.items()):
        save(f"{pre}/{n}", ruin(piece, 700 + i, SWAPS, DEBRIS, 0.4))
    pool(f"{pre}/buildings", [(f"{pre}/{n}", w) for n, (_, w) in pieces.items() if n != "mastaba"])
    b = f"wildwood:{pre}/buildings"
    save(f"{pre}/lane", ruin(street(PATH, 17, [(4, "north", b), (12, "south", b)]), 7, {}, DEBRIS, 0))
    pool(f"{pre}/lane", [(f"{pre}/lane", 1)], "terrain_matching")
    save(f"{pre}/square", ruin(village_shrine(r, f"wildwood:{pre}/lane"), 9, SWAPS, DEBRIS, 0.5))
    pool(f"{pre}/square", [(f"{pre}/square", 1)])
    structure("egyptian_ruins", f"{pre}/square", ["minecraft:desert", "minecraft:badlands"], size=3, distance=80)


def build():
    for name, cfg in REGIONS.items():
        build_region(name, cfg)
    r = dict(REGIONS["upper"], name="upper")
    for n, piece, biomes, adapt, height in (
            ("necropolis", necropolis(r), ["minecraft:desert"], "beard_thin", 0),
            ("fortress", fortress(r), ["minecraft:desert", "minecraft:badlands"], "beard_thin", 0),
            ("oasis", oasis(r), ["minecraft:desert"], "beard_thin", 0),
            ("landing", landing(r), ["minecraft:river"], "none", -4)):
        save(f"egyptian/{n}", piece); pool(f"egyptian/{n}", [(f"egyptian/{n}", 1)])
        structure(f"egyptian_{n}", f"egyptian/{n}", biomes, size=1, height=height, adapt=adapt)
    build_ruins()
    names = [f"egyptian_{n}{s}" for n in REGIONS for s in ("", "_village")]
    special = ["egyptian_necropolis", "egyptian_fortress", "egyptian_oasis", "egyptian_ruins"]
    structure_set("egyptian", [(n, 3 if n.endswith("village") else 2) for n in names] + [(n, 2) for n in special],
                  32, 12, 31415926)
    structure_set("egyptian_landing", [("egyptian_landing", 1)], 18, 7, 31415927)
    dump(f"{OWN}/tags/worldgen/structure/egyptian.json",
         {"values": [f"wildwood:{n}" for n in names + special + ["egyptian_landing"]]})

    loot("egyptian_house", [("bread", 1, 4, 10), ("wheat", 2, 8, 8), ("string", 1, 5, 5), ("emerald", 1, 3, 4),
                            ("clay_ball", 2, 6, 4)])
    loot("egyptian_rich", [("gold_ingot", 1, 5, 10), ("lapis_lazuli", 2, 8, 8), ("emerald", 2, 6, 6),
                           ("paper", 2, 8, 5), ("golden_apple", 1, 1, 1)])
    loot("egyptian_temple", [("gold_ingot", 1, 4, 8), ("lapis_lazuli", 2, 6, 8), ("candle", 1, 4, 5), ("bread", 2, 6, 5)])
    loot("egyptian_tomb", [("gold_ingot", 2, 7, 10), ("lapis_lazuli", 3, 9, 8), ("emerald", 2, 6, 5),
                           ("diamond", 1, 2, 2), ("bone", 1, 5, 6), ("rotten_flesh", 1, 4, 3)], (4, 7))
    loot("egyptian_fort", [("arrow", 4, 16, 10), ("bread", 1, 5, 8), ("copper_ingot", 2, 7, 6), ("bow", 1, 1, 2),
                           ("shield", 1, 1, 2)])
    lang({f"role.wildwood.egyptian.{k}": v for k, v in {
        "farmer": ("Campesino", "Farmer"), "priest": ("Sacerdote", "Priest"), "scholar": ("Escriba", "Scribe"),
        "merchant": ("Funcionario comerciante", "Trade Official"), "weaver": ("Tejedora de lino", "Linen Weaver"),
        "mason": ("Cantero y alfarero", "Stoneworker"), "smith": ("Orfebre", "Metalworker"),
        "soldier": ("Soldado", "Soldier"), "armorer": ("Armero", "Armourer"), "archer": ("Arquero", "Archer"),
        "fisher": ("Pescador del Nilo", "Nile Fisher"), "cook": ("Cervecero", "Brewer"),
        "tanner": ("Curtidor", "Tanner"), "citizen": ("Habitante", "Townsfolk"), "child": ("Niño", "Child")}.items()})
    print("egipto ok")


if __name__ == "__main__":
    build()
