"""Polis, aldeas, acrópolis, puertos y ruinas de la Grecia clásica (siglos V-IV a. C.).
Uso: python3 tools/generate_greece.py"""
import math, random
from antiquity import *

W = "wildwood:"
TILE, TSTAIR, COL, AMPHORA = W + "greek_roof_tiles", W + "greek_roof_tile_stairs", W + "greek_column", W + "amphora"
CAP = {"doric": W + "greek_doric_capital", "ionic": W + "greek_ionic_capital", "corinthian": W + "greek_corinthian_capital"}
MARBLE, MARBLE_STEP = "smooth_quartz", "smooth_quartz_stairs"

# región: paleta (encalado, zócalo, mármol del templo), orden, biomas
REGIONS = {
    "attica": dict(wall="white_concrete", base="stone_bricks", order="doric", biomes=["minecraft:plains"]),
    "ionia": dict(wall="white_concrete", base="polished_diorite", order="ionic", biomes=["minecraft:flower_forest"]),
    "laconia": dict(wall="white_terracotta", base="cobblestone", order="doric", biomes=["minecraft:savanna"]),
    "macedonia": dict(wall="calcite", base="stone_bricks", order="doric", biomes=["minecraft:meadow", "minecraft:forest"]),
}
PATH, GROUND = "gravel", "grass_block"


def new(sx, sy, sz, r, ground=GROUND, air=True):
    p = Build(sx, sy, sz, ground, "greek", r["name"], air)
    p.r = r
    return p


def column(p, x, z, y0, h, order):
    p.fill(x, y0, z, x, y0 + h - 2, z, COL)
    p.set(x, y0 + h - 1, z, CAP[order])


def roof(p, x1, x2, z1, z2, y, pediment=None):
    """Dos aguas de poca pendiente (sube 1 cada 2), cumbrera norte-sur y frontones en los extremos."""
    i = 0
    while x1 + 2 * i <= x2 - 2 * i:
        a, b = x1 + 2 * i, x2 - 2 * i
        for z in range(z1, z2 + 1):
            p.stair(a, y + i, z, TSTAIR, "east")
            if b != a:
                p.stair(b, y + i, z, TSTAIR, "west")
            for x in (a + 1, b - 1):
                if a < x < b:
                    p.set(x, y + i, z, TILE)
        for z in (z1 + 1, z2 - 1):
            for x in range(a + 2, b - 1):
                p.set(x, y + i, z, pediment or p.r["wall"])
        i += 1


def door(p, x, y, z, facing="south"):
    for half, yy in (("lower", y), ("upper", y + 1)):
        p.set(x, yy, z, f"oak_door[facing={facing},half={half},hinge=left]")


def window(p, x, y, z, axis="x"):
    sides = "east=true,west=true" if axis == "x" else "north=true,south=true"
    p.set(x, y, z, f"oak_fence[{sides}]")


# ---------------------------------------------------------------- viviendas
def house_poor(r, role="farmer"):
    p = new(9, 9, 11, r)
    p.fill(1, 0, 1, 7, 0, 9, "coarse_dirt")
    p.shell(1, 1, 5, 7, 3, 9, r["wall"]); p.fill(2, 1, 6, 6, 3, 8, "air"); p.fill(2, 0, 6, 6, 0, 8, "packed_mud")
    p.ring(1, 1, 5, 7, 9, r["base"])
    roof(p, 0, 8, 4, 10, 4)
    p.fill(2, 4, 6, 6, 4, 8, "air")
    door(p, 4, 1, 5); window(p, 2, 2, 5); window(p, 6, 2, 9)
    # patio delantero tapiado
    for x in (1, 7):
        p.fill(x, 1, 2, x, 2, 4, r["wall"])
    for x in (1, 2, 6, 7):
        p.fill(x, 1, 1, x, 2, 1, r["wall"])
    p.set(4, 0, 0, PATH); p.set(2, 1, 3, AMPHORA); p.set(6, 1, 3, "campfire[lit=true]")
    p.bed(2, 1, 7, "south"); p.bed(6, 1, 7, "south")
    p.set(4, 1, 8, "barrel[facing=up]"); p.set(3, 1, 8, "candle[candles=2,lit=true]")
    p.chest(5, 1, 8, "greek_house")
    p.person(4, 1, 3, role, work=(5, 1, 2))
    p.entry(4, PATH)
    return p


def courtyard_house(r, size, role, rich=False):
    """Casa de patio interior: cuatro alas alrededor, tejados que vierten al patio y una sola puerta a la calle."""
    n = size
    wing = 4 if not rich else 5
    hi = n - 2
    p = new(n, 10, n, r)
    mid = n // 2
    p.fill(1, 0, 1, hi, 0, hi, "packed_mud")
    p.shell(1, 1, 1, hi, 4, hi, r["wall"]); p.fill(2, 1, 2, hi - 1, 4, hi - 1, "air")
    p.ring(1, 1, 1, hi, hi, r["base"])
    a, b = 1 + wing, hi - wing
    p.ring(a, 1, a, b, b, r["wall"]); p.ring(a, 2, a, b, b, r["wall"]); p.ring(a, 3, a, b, b, r["wall"])
    p.fill(a + 1, 0, a + 1, b - 1, 0, b - 1, W + "greek_mosaic" if rich else "cobblestone")
    for i in range(wing + 1):                                    # tejado inclinado hacia el patio
        y = 6 - (i + 1) // 2
        x1, x2 = i, n - 1 - i
        for x in range(x1, x2 + 1):
            p.stair(x, y, x1, TSTAIR, "north") if i % 2 == 0 else p.set(x, y, x1, TILE)
            p.stair(x, y, x2, TSTAIR, "south") if i % 2 == 0 else p.set(x, y, x2, TILE)
        for z in range(x1 + 1, x2):
            p.stair(x1, y, z, TSTAIR, "west") if i % 2 == 0 else p.set(x1, y, z, TILE)
            p.stair(x2, y, z, TSTAIR, "east") if i % 2 == 0 else p.set(x2, y, z, TILE)
    p.fill(mid, 1, 1, mid, 3, a, "air"); door(p, mid, 1, 1); p.set(mid, 3, 1, r["base"])
    p.set(mid, 0, 0, PATH); p.set(mid, 0, 1, r["base"])
    # pasos entre el patio y las alas
    for x, z in ((a, mid), (b, mid), (mid, b)):
        p.fill(x, 1, z, x, 2, z, "air")
    # tabiques en las esquinas, con hueco
    for z in (a, b):
        for x in list(range(2, a)) + list(range(b + 1, hi)):
            p.fill(x, 1, z, x, 3, z, r["wall"])
        p.fill(3, 1, z, 3, 2, z, "air"); p.fill(hi - 2, 1, z, hi - 2, 2, z, "air")
    for c in (3, hi - 2):
        window(p, c, 2, 1); window(p, c, 2, hi)
    # patio: altar doméstico y pozo
    p.set(mid, 1, mid, "chiseled_quartz_block"); p.set(mid, 2, mid, "candle[candles=3,lit=true]")
    p.set(a + 1, 0, b - 1, "water"); p.set(b - 1, 1, b - 1, "flower_pot")
    if rich:
        for x in (a + 1, b - 1):
            for z in (a + 1, b - 1):
                if (x, z) != (a + 1, b - 1):
                    column(p, x, z, 1, 4, r["order"])
        p.set(b - 1, 1, b - 1, "air"); column(p, b - 1, b - 1, 1, 4, r["order"])
        # andrón: sala de banquetes con lechos (klinai) y mesas bajas
        p.fill(2, 0, 2, a - 1, 0, a - 1, W + "greek_mosaic")
        for x in range(2, a):
            p.stair(x, 1, 2, "dark_oak_stairs", "north")
        for z in range(3, a - 1):
            p.stair(2, 1, z, "dark_oak_stairs", "west")
        for x in range(3, a - 1):
            p.set(x, 3, 1, W + "greek_fresco")
        p.set(4, 1, 4, "dark_oak_trapdoor[half=bottom,open=false,facing=north]"); p.set(a - 1, 1, 2, AMPHORA)
    else:
        p.set(2, 1, 2, AMPHORA); p.set(3, 1, 2, "barrel[facing=up]")
    # gineceo (telar), cocina y dormitorios
    p.set(hi - 1, 1, 2, "loom[facing=south]"); p.set(hi - 2, 1, 2, "white_wool")
    p.set(mid - 1, 1, hi - 1, "smoker[facing=north]"); p.set(mid + 1, 1, hi - 1, "cauldron")
    p.set(mid, 1, hi - 1, "barrel[facing=up]"); p.set(mid + 2, 1, hi - 1, AMPHORA)
    p.bed(2, 1, hi - 2, "south"); p.bed(hi - 1, 1, hi - 2, "south")
    p.chest(hi - 1, 1, 3, "greek_rich" if rich else "greek_house", "west")
    p.set(3, 1, hi - 1, "candle[candles=2,lit=true]"); p.set(hi - 2, 1, hi - 1, "candle[candles=2,lit=true]")
    p.person(mid - 1, 1, a + 1, role, work=(2, 1, mid))
    p.person(mid + 1, 1, b - 1, "weaver", work=(hi - 1, 1, mid))
    if rich:
        p.person(mid, 1, a + 1, "child")
    p.entry(mid, PATH)
    return p


def workshop(r, role, kind):
    """Taller abierto a la calle con vivienda detrás."""
    p = new(11, 9, 12, r)
    p.fill(1, 0, 1, 9, 0, 10, "packed_mud")
    p.shell(1, 1, 6, 9, 3, 10, r["wall"]); p.fill(2, 1, 7, 8, 3, 9, "air"); p.ring(1, 1, 6, 9, 10, r["base"])
    for x in (1, 9):
        p.fill(x, 1, 2, x, 3, 5, r["wall"])
    for x in (1, 4, 6, 9):
        p.fill(x, 1, 2, x, 3, 2, "stripped_oak_log")
    roof(p, 0, 10, 1, 11, 4)
    p.fill(2, 4, 3, 8, 4, 9, "air")
    door(p, 5, 1, 6)
    p.bed(2, 1, 8, "south"); p.chest(8, 1, 9, "greek_house"); p.set(5, 1, 9, "candle[candles=2,lit=true]")
    stock = {"potter": (AMPHORA, "decorated_pot", "furnace[facing=north]"),
             "smith": ("anvil[facing=east]", "furnace[facing=north]", "water_cauldron[level=3]"),
             "mason": ("chiseled_quartz_block", "quartz_pillar", "smooth_quartz_slab"),
             "weaver": ("white_wool", "red_wool", "blue_wool"),
             "oil": (AMPHORA, "cauldron", "barrel[facing=up]"),
             "fisher": ("barrel[facing=up]", "water_cauldron[level=3]", AMPHORA)}[kind]
    for x, b in zip((2, 3, 8), stock):
        p.set(x, 1, 5, b)
    p.set(8, 1, 3, AMPHORA)
    p.person(5, 1, 4, role, work=(7, 1, 5))
    p.entry(5, PATH)
    return p


def farm(r):
    """Olivar y huerto de cereal con cerca de piedra."""
    p = new(15, 7, 15, r)
    for x in (1, 13):
        p.fill(x, 1, 1, x, 1, 13, "cobblestone_slab")
    for z in (1, 13):
        p.fill(1, 1, z, 13, 1, z, "cobblestone_slab")
    p.fill(6, 1, 1, 8, 1, 1, "air")
    p.fill(7, 0, 1, 7, 0, 12, PATH)
    for x, z in ((3, 3), (3, 7), (3, 11), (5, 5), (5, 9)):
        p.fill(x, 1, z, x, 2, z, "oak_log")
        p.fill(x - 1, 3, z - 1, x + 1, 3, z + 1, "azalea_leaves[persistent=true]")
        p.set(x, 4, z, "flowering_azalea_leaves[persistent=true]")
    for x in range(9, 13):
        for z in range(3, 12):
            p.set(x, 0, z, "water" if x == 11 else "farmland[moisture=7]")
            if x != 11:
                p.set(x, 1, z, "wheat[age=5]")
    p.set(8, 1, 12, "hay_block[axis=y]"); p.set(6, 1, 12, AMPHORA)
    p.person(8, 1, 5, "farmer", work=(8, 1, 3))
    p.animal(5, 1, 12, "goat")
    p.entry(7, PATH)
    return p


# ---------------------------------------------------------------- edificios públicos
def temple(r, nx=6, nz=9):
    """Templo períptero: tres gradas, peristilo, pronaos, naos con la estatua de culto y dos frontones."""
    order = r["order"]
    w, d = 3 * (nx - 1) + 5, 2 * (nz - 1) + 11
    p = new(w, 18, d, r)
    mid = w // 2
    for i in range(3):                                           # crepidoma
        p.fill(i, i + 1, 2 + i, w - 1 - i, i + 1, d - 1 - i, MARBLE)
    for x in range(mid - 2, mid + 3):
        for i in range(3):
            p.stair(x, i + 1, 2 + i, MARBLE_STEP, "south")
            p.fill(x, i + 1, 0, x, i + 1, 1 + i, "air")
    xs = [2 + 3 * i for i in range(nx)]
    zs = [4 + round(i * (d - 8) / (nz - 1)) for i in range(nz)]
    for x in xs:
        for z in (zs[0], zs[-1]):
            column(p, x, z, 4, 6, order)
    for z in zs[1:-1]:
        column(p, xs[0], z, 4, 6, order); column(p, xs[-1], z, 4, 6, order)
    x1, x2, z1, z2 = 5, w - 6, zs[2], zs[-2]
    p.fill(x1, 3, zs[1], x2, 3, z2, W + "greek_mosaic")
    for x in (x1, x2):
        p.fill(x, 4, zs[1], x, 9, z2, r["wall"])
    p.fill(x1, 4, z2, x2, 9, z2, r["wall"])
    p.fill(x1, 4, z1, x2, 9, z1, r["wall"]); p.fill(mid - 1, 4, z1, mid + 1, 7, z1, "air")
    for x in (mid - 2, mid + 2):
        column(p, x, zs[1], 4, 6, order)
    # estatua de culto (mármol y atributos de oro), mesa de ofrendas
    zz = z2 - 2
    p.fill(mid - 1, 4, zz, mid + 1, 4, zz, "chiseled_quartz_block")
    p.fill(mid, 5, zz, mid, 6, zz, "quartz_pillar"); p.set(mid, 7, zz, "polished_diorite")
    p.set(mid - 1, 6, zz, "end_rod[facing=west]"); p.set(mid + 1, 6, zz, "end_rod[facing=east]")
    p.set(mid, 8, zz, "gold_block")
    p.set(mid, 4, zz - 2, "quartz_slab[type=bottom]")
    for x in (mid - 2, mid, mid + 2):
        p.set(x, 7, z2, W + "greek_fresco")
    for x in (x1 + 1, x2 - 1):
        p.set(x, 4, zz, "campfire[lit=true]"); p.set(x, 4, z1 + 1, AMPHORA)
    p.chest(x1 + 1, 4, z2 - 1, "greek_temple", "east")
    p.ring(1, 10, 3, w - 2, d - 2, MARBLE)                       # arquitrabe
    p.ring(1, 11, 3, w - 2, d - 2, W + "greek_meander")          # friso
    p.fill(x1, 10, z1, x2, 10, z2, "stripped_oak_log[axis=x]")
    roof(p, 0, w - 1, 2, d - 1, 12, pediment=MARBLE)
    for z in (3, d - 2):
        p.set(mid, 13, z, W + "greek_wave")
    p.person(mid, 4, z1 + 2, "priest", work=(mid - 1, 4, z1 + 3), level=2)
    p.set(mid, 0, 0, PATH)
    p.entry(mid, PATH)
    return p


def tholos(r):
    """Santuario circular de columnas corintias con altar."""
    p = new(15, 13, 15, r)
    c = 7
    for x in range(15):
        for z in range(15):
            d = math.hypot(x - c, z - c)
            if d <= 6.4:
                p.set(x, 1, z, MARBLE); p.set(x, 7, z, W + "greek_meander" if d > 4.6 else "stripped_oak_log")
            for i, rad in enumerate((6.6, 4.8, 3.0, 1.2)):
                if d <= rad:
                    p.set(x, 8 + i, z, TILE)
    for k in range(12):
        x, z = round(c + 5.5 * math.cos(k * math.pi / 6)), round(c + 5.5 * math.sin(k * math.pi / 6))
        column(p, x, z, 2, 5, "corinthian")
    for x in range(6, 9):
        p.stair(x, 1, 0, MARBLE_STEP, "south")
    p.set(c, 2, c, "chiseled_quartz_block"); p.set(c, 3, c, "campfire[lit=true]")
    p.chest(c, 2, c + 2, "greek_temple"); p.set(c - 2, 2, c, AMPHORA); p.set(c + 2, 2, c, AMPHORA)
    p.set(c, 12, c, "gold_block")
    p.person(c, 2, c - 3, "priest", work=(c - 2, 2, c - 2), level=2)
    p.entry(c, PATH)
    return p


def theatre(r):
    """Teatro: orquesta circular, gradas semicirculares con escalerillas y skene con proskenio."""
    p = new(31, 14, 24, r)
    cx, cz = 15, 8
    p.fill(1, 0, 1, 29, 0, 22, "stone")
    for x in range(31):
        for z in range(24):
            dx, dz = x - cx, z - cz
            d = math.hypot(dx, dz)
            if d <= 5.4:
                p.set(x, 0, z, "smooth_sandstone" if d < 4.6 else MARBLE)
            elif 6 <= d < 15 and dz >= -1:
                row = int(d - 6)
                h = row + 1
                if row == 4:                                    # pasillo horizontal (diazoma)
                    p.fill(x, 1, z, x, h - 1, z, "stone_bricks"); continue
                p.fill(x, 1, z, x, h - 1, z, "stone_bricks") if h > 1 else None
                facing = ("east" if dx > 0 else "west") if abs(dx) > dz else "south"
                ang = math.degrees(math.atan2(dz, dx))
                aisle = any(abs(ang - a) < 3.2 for a in (45, 90, 135))
                p.stair(x, h, z, "smooth_sandstone_stairs" if aisle else "stone_brick_stairs", facing)
    p.set(cx, 1, cz, "chiseled_quartz_block"); p.set(cx, 2, cz, "candle[candles=4,lit=true]")   # thymele
    # skene al norte, con paso lateral (párodos)
    p.shell(7, 1, 1, 23, 5, 3, r["wall"]); p.fill(8, 1, 2, 22, 4, 2, "air")
    for x in range(8, 23, 2):
        column(p, x, 4, 1, 4, r["order"])
    p.fill(7, 5, 4, 23, 5, 4, W + "greek_meander")
    for x in (10, 20):
        door(p, x, 1, 3)
    for x in range(7, 24):
        p.stair(x, 6, 1, TSTAIR, "south"); p.set(x, 6, 2, TILE); p.set(x, 6, 3, TILE); p.stair(x, 6, 4, TSTAIR, "north")
    p.set(9, 1, 2, AMPHORA); p.chest(12, 1, 2, "greek_house", "south")
    p.fill(3, 0, 0, 3, 0, 8, PATH); p.fill(3, 0, 0, 15, 0, 0, PATH)
    p.person(cx - 2, 1, cz, "scholar", work=(cx - 3, 1, cz + 1))
    p.person(cx + 2, 1, cz, "citizen")
    p.entry(15, PATH)
    return p


def gymnasium(r):
    """Gimnasio y palestra: patio de arena rodeado de pórticos, baño, vestuario y exedra para lecciones."""
    p = new(27, 10, 27, r)
    p.fill(1, 0, 1, 25, 0, 25, "stone_bricks")
    p.shell(1, 1, 1, 25, 4, 25, r["wall"]); p.fill(2, 1, 2, 24, 4, 24, "air")
    p.fill(7, 0, 7, 19, 0, 19, "sand")
    for i in range(6, 21, 2):
        for x, z in ((i, 6), (i, 20), (6, i), (20, i)):
            if not (x == 13 and z == 6):
                column(p, x, z, 1, 4, r["order"])
    for k in range(6):                                           # tejado del pórtico, vierte al patio
        y = 6 - (k + 1) // 2
        a, b = k, 26 - k
        for x in range(a, b + 1):
            p.set(x, y, a, TILE); p.set(x, y, b, TILE)
            p.set(a, y, x, TILE); p.set(b, y, x, TILE)
    p.fill(12, 1, 1, 14, 3, 1, "air")
    for x in (11, 15):
        column(p, x, 1, 1, 4, "doric")
    # baño (lutrón)
    p.fill(2, 1, 20, 5, 1, 24, MARBLE); p.fill(3, 1, 21, 4, 1, 23, "water")
    # vestuario: bancos, ánforas de aceite
    for z in range(3, 6):
        p.stair(2, 1, z, "oak_stairs", "west")
    p.set(2, 1, 2, AMPHORA); p.set(3, 1, 2, AMPHORA); p.chest(4, 1, 2, "greek_house", "south")
    # exedra
    for x in range(21, 25):
        p.stair(x, 1, 24, "quartz_stairs", "south")
    p.set(22, 1, 22, "lectern[facing=south]")
    for x, z in ((9, 9), (17, 17)):
        p.set(x, 1, z, "hay_block[axis=y]")                     # sacos de entrenamiento
    p.set(13, 1, 13, "quartz_pillar"); p.set(13, 2, 13, "chiseled_quartz_block")
    p.person(22, 1, 21, "scholar", level=2)
    for x, z in ((10, 12), (16, 14), (12, 17)):
        p.person(x, 1, z, "citizen")
    p.set(13, 0, 0, PATH)
    p.entry(13, PATH)
    return p


def stoa(r):
    """Stoa comercial: galería de columnas y fila de tiendas al fondo."""
    p = new(27, 10, 13, r)
    p.fill(1, 0, 1, 25, 0, 11, "polished_andesite")
    p.fill(1, 1, 7, 25, 4, 11, r["wall"])
    goods = [("merchant", AMPHORA, "barrel[facing=up]"), ("potter", "decorated_pot", AMPHORA),
             ("cook", "barrel[facing=up]", "hay_block[axis=y]"), ("weaver", "red_wool", "blue_wool"),
             ("tanner", "barrel[facing=up]", "brown_wool"), ("merchant", "chiseled_bookshelf[facing=north]", AMPHORA)]
    for i, (role, a, b) in enumerate(goods):
        x = 2 + i * 4
        p.fill(x, 1, 8, x + 2, 3, 10, "air"); p.fill(x, 1, 7, x + 2, 3, 7, "air")
        p.set(x, 1, 10, a); p.set(x + 1, 1, 10, b)
        p.set(x, 1, 7, "smooth_stone_slab[type=top]")
        p.person(x + 1, 1, 9, "merchant" if role == "potter" else role, work=(x + 2, 1, 10))
    for x in range(1, 26, 3):
        column(p, x, 2, 1, 5, r["order"])
    p.fill(1, 5, 7, 25, 5, 11, r["wall"])
    p.fill(1, 6, 2, 25, 6, 2, W + "greek_meander")
    for x in range(1, 26):
        p.stair(x, 6, 1, TSTAIR, "south")
        for z in range(3, 6):
            p.set(x, 6, z, TILE)
        for z in range(6, 10):
            p.set(x, 7, z, TILE)
        for z in (10, 11):
            p.set(x, 6, z, TILE)
    p.set(13, 0, 0, PATH)
    p.entry(13, PATH)
    return p


def monument(r):
    """Heroon: estatua de un hoplita sobre pedestal."""
    p = new(7, 10, 8, r)
    p.fill(1, 1, 2, 5, 1, 6, r["base"]); p.fill(2, 2, 3, 4, 3, 5, MARBLE); p.ring(2, 3, 3, 4, 5, W + "greek_wave")
    p.fill(3, 4, 4, 3, 5, 4, "cut_copper"); p.set(3, 6, 4, "exposed_cut_copper")
    p.set(2, 5, 4, "end_rod[facing=up]"); p.set(4, 5, 4, "cut_copper_slab[type=top]")
    p.set(3, 7, 4, "red_carpet")
    p.set(1, 2, 2, AMPHORA); p.set(5, 2, 2, "candle[candles=3,lit=true]")
    p.entry(3, PATH)
    return p


def agora(r, pools, path=PATH):
    """Centro cívico: enlosado, altar de los dioses, fuente, puestos, hermas y dos stoas menores."""
    n, m = 29, 14
    p = new(n, 9, n, r, path)
    for x in range(2, n - 2):
        for z in range(2, n - 2):
            p.set(x, 0, z, "polished_andesite" if (x // 3 + z // 3) % 2 else "smooth_stone")
    p.fill(m, 0, 0, m, 0, n - 1, MARBLE); p.fill(0, 0, m, n - 1, 0, m, MARBLE)
    p.fill(13, 1, 13, 15, 1, 15, MARBLE); p.fill(14, 2, 13, 14, 2, 15, W + "greek_meander")
    p.set(14, 3, 14, "campfire[lit=true]")
    # fuente cubierta
    p.fill(3, 1, 3, 9, 1, 7, r["base"]); p.fill(4, 1, 4, 8, 1, 6, "water")
    for x in (3, 6, 9):
        column(p, x, 7, 2, 4, "doric"); column(p, x, 3, 2, 4, "doric")
    p.fill(3, 6, 3, 9, 6, 7, TILE)
    # puestos con toldo
    for x0, z0, cloth, role in ((19, 4, "red", "merchant"), (19, 20, "blue", "fisher"), (4, 20, "yellow", "farmer")):
        for x in (x0, x0 + 4):
            for z in (z0, z0 + 3):
                p.fill(x, 1, z, x, 2, z, "oak_fence")
        p.fill(x0, 3, z0, x0 + 4, 3, z0 + 3, f"{cloth}_carpet")
        p.set(x0 + 1, 1, z0 + 2, AMPHORA); p.set(x0 + 2, 1, z0 + 2, "barrel[facing=up]"); p.set(x0 + 3, 1, z0 + 2, "decorated_pot")
        p.person(x0 + 2, 1, z0 + 1, role, work=(x0 + 3, 1, z0 + 1))
    for x, z in ((11, 11), (17, 11), (11, 17), (17, 17)):       # hermas
        p.set(x, 1, z, "quartz_pillar"); p.set(x, 2, z, "chiseled_quartz_block")
    p.set(17, 1, 14, "bell[attachment=floor,facing=east]")
    p.set(11, 1, 14, "lectern[facing=east]")
    p.person(10, 1, 14, "scholar"); p.person(14, 1, 10, "citizen"); p.person(18, 1, 17, "child")
    plaza_exits(p, m, n, pools, MARBLE)
    return p


def village_square(r, pool_name, path=PATH):
    p = new(15, 9, 15, r, path)
    p.fill(5, 1, 5, 9, 1, 9, r["base"]); p.fill(6, 1, 6, 8, 1, 8, "water")
    for x in (5, 9):
        for z in (5, 9):
            column(p, x, z, 2, 3, "doric")
    p.fill(5, 5, 5, 9, 5, 9, TILE); p.fill(6, 6, 6, 8, 6, 8, TILE)
    p.set(2, 1, 2, "chiseled_quartz_block"); p.set(2, 2, 2, "candle[candles=3,lit=true]")
    p.set(12, 1, 12, "bell[attachment=floor,facing=north]"); p.set(12, 1, 2, AMPHORA)
    p.person(3, 1, 7, "citizen"); p.person(11, 1, 7, "farmer", work=(12, 1, 7))
    plaza_exits(p, 7, 15, (pool_name,) * 4, path)
    return p


def stele(p, length):
    for x, z in ((2, 0), (length - 3, 4)):
        p.set(x, 0, z, "stone_bricks"); p.set(x, 1, z, "quartz_pillar"); p.set(x, 2, z, W + "greek_wave")


# ---------------------------------------------------------------- yacimientos especiales
def acropolis(r):
    """Recinto elevado: tres terrazas con muros de contención, escalinata, propileos, templo y tholos."""
    p = new(43, 34, 47, r)
    for i in range(3):
        x1, x2, z1, z2 = 1 + i * 2, 41 - i * 2, 5 + i * 3, 45 - i * 2
        y1, y2 = 1 + i * 3, 3 + i * 3
        p.fill(x1, y1, z1, x2, y2, z2, "stone")
        for y in range(y1, y2 + 1):
            p.ring(x1, y, z1, x2, z2, "stone_bricks" if y < y2 else "smooth_stone")
    for k in range(9):                                           # escalinata central
        z = 3 + k
        for x in range(18, 25):
            p.fill(x, 1, z, x, k, z, "stone_bricks") if k else None
            p.stair(x, k + 1, z, "stone_brick_stairs", "south")
            p.fill(x, k + 2, z, x, min(33, k + 6), z, "air")
    top = 9
    p.fill(8, top, 12, 34, top, 40, "smooth_stone")
    for x in (16, 18, 24, 26):                                   # propileos
        for z in (12, 15):
            column(p, x, z, top + 1, 5, "doric")
    p.fill(16, top + 6, 12, 26, top + 6, 15, W + "greek_meander")
    roof(p, 15, 27, 11, 16, top + 7, pediment=MARBLE)
    big = temple(r, nx=6, nz=9)                                  # 20 x 27
    p.paste(big, 11, top, 16)
    for x, z in ((9, 14), (33, 14), (9, 38), (33, 38)):
        p.fill(x, top + 1, z, x, top + 2, z, "quartz_pillar"); p.set(x, top + 3, z, "campfire[lit=true]")
    p.fill(21, 0, 0, 21, 0, 2, PATH)
    return p


def port(r):
    """Puerto: dársena propia excavada, muelle, almacenes (neoria), aduana y barca. y=3 es el nivel del suelo."""
    p = new(33, 14, 33, r, None, air=False)
    g = 3
    p.fill(0, 0, 0, 32, 0, 32, "sandstone")
    p.fill(0, 1, 0, 32, g - 1, 32, "sandstone")
    p.fill(0, g, 0, 32, g, 32, "smooth_stone")
    p.fill(0, g + 1, 0, 32, 13, 32, "air")
    p.fill(6, 1, 14, 26, g, 32, "water"); p.fill(6, 0, 14, 26, 0, 32, "gravel")
    for x in (5, 27):
        p.fill(x, 1, 14, x, g, 32, "stone_bricks")
    p.fill(5, 1, 13, 27, g, 13, "stone_bricks")
    p.fill(15, g, 14, 17, g, 24, "oak_planks")                  # embarcadero
    for z in (18, 24):
        for x in (15, 17):
            p.fill(x, 1, z, x, g + 1, z, "oak_log")
    # barca
    p.fill(9, g, 19, 11, g, 26, "spruce_planks"); p.fill(10, g, 20, 10, g, 25, "air")
    p.fill(10, g - 1, 20, 10, g - 1, 25, "spruce_planks")
    p.fill(10, g + 1, 22, 10, g + 6, 22, "oak_fence"); p.fill(8, g + 4, 22, 12, g + 6, 22, "white_wool")
    p.set(10, g + 7, 22, "oak_fence")
    for x in (19, 21, 23):
        p.set(x, g + 1, 13, "barrel[facing=up]"); p.set(x, g + 1, 11, AMPHORA)
    for x0, z0, role in ((1, 1, "merchant"), (23, 1, "merchant")):   # almacén y aduana
        p.shell(x0, g + 1, z0, x0 + 8, g + 4, z0 + 8, r["wall"]); p.fill(x0 + 1, g + 1, z0 + 1, x0 + 7, g + 4, z0 + 7, "air")
        p.fill(x0, g + 5, z0, x0 + 8, g + 5, z0 + 8, TILE); p.fill(x0 + 1, g + 6, z0 + 2, x0 + 7, g + 6, z0 + 6, TILE)
        p.fill(x0 + 3, g + 1, z0 + 8, x0 + 5, g + 3, z0 + 8, "air")
        for k in range(1, 8):
            p.set(x0 + k, g + 1, z0 + 1, AMPHORA if k % 2 else "barrel[facing=up]")
        p.bed(x0 + 1, g + 1, z0 + 4); p.chest(x0 + 7, g + 1, z0 + 4, "greek_house", "west")
        p.person(x0 + 4, g + 1, z0 + 4, role, work=(x0 + 6, g + 1, z0 + 6))
    for z in (15, 21, 27):
        p.set(3, g + 1, z, "barrel[facing=up]"); p.set(29, g + 1, z, AMPHORA)
    p.person(16, g + 1, 16, "fisher", work=(14, g + 1, 12))
    p.person(3, g + 1, 18, "fisher", work=(2, g + 1, 18))
    p.person(29, g + 1, 24, "citizen")
    return p


# ---------------------------------------------------------------- ensamblado
def town_pieces(r):
    """(piezas de viviendas con peso para polis, idem para aldea, edificios singulares)"""
    houses = {
        "house_poor": (house_poor(r), 3, 6),
        "house": (courtyard_house(r, 15, "citizen"), 5, 2),
        "house_rich": (courtyard_house(r, 19, "scholar", rich=True), 2, 0),
        "potter": (workshop(r, "mason", "potter"), 2, 1),
        "smith": (workshop(r, "smith", "smith"), 1, 1),
        "armorer": (workshop(r, "armorer", "smith"), 1, 0),
        "sculptor": (workshop(r, "mason", "mason"), 1, 0),
        "weaver": (workshop(r, "weaver", "weaver"), 1, 1),
        "oil": (workshop(r, "farmer", "oil"), 1, 2),
        "fletcher": (workshop(r, "archer", "oil"), 1, 1),
        "farm": (farm(r), 2, 5),
        "monument": (monument(r), 1, 1),
    }
    singular = {"temple": temple(r), "theatre": theatre(r), "gymnasium": gymnasium(r), "stoa": stoa(r),
                "sanctuary": tholos(r)}
    return houses, singular


def build_region(name, cfg):
    r = dict(cfg, name=name)
    pre = f"greek/{name}"
    houses, singular = town_pieces(r)
    for n, (piece, _, _) in houses.items():
        save(f"{pre}/{n}", piece)
    for n, piece in singular.items():
        save(f"{pre}/{n}", piece)
        pool(f"{pre}/{n}", [(f"{pre}/{n}", 1)])
    pool(f"{pre}/houses", [(f"{pre}/{n}", w) for n, (_, w, _) in houses.items() if w])
    pool(f"{pre}/village_houses", [(f"{pre}/{n}", w) for n, (_, _, w) in houses.items() if w])
    # polis: N vía sagrada (templo), E vía comercial (stoa), S teatro, O gimnasio
    h = f"wildwood:{pre}/houses"
    lanes = f"wildwood:{pre}/lanes"
    ways = {"sacred": "temple", "market": "stoa", "civic": "theatre", "athletic": "gymnasium"}
    for way, building in ways.items():
        save(f"{pre}/way_{way}", street(PATH, 23, [(4, "south", lanes), (5, "north", h), (11, "south", h),
                                                   (12, "north", lanes)], f"wildwood:{pre}/{building}", stele))
        pool(f"{pre}/way_{way}", [(f"{pre}/way_{way}", 1)], "terrain_matching")
    save(f"{pre}/lane", street(PATH, 15, [(4, "north", h), (4, "south", h), (11, "north", h), (11, "south", h)]))
    save(f"{pre}/lane_sanctuary", street(PATH, 13, [(6, "north", h), (6, "south", h)], f"wildwood:{pre}/sanctuary"))
    pool(f"{pre}/lanes", [(f"{pre}/lane", 4), (f"{pre}/lane_sanctuary", 1)], "terrain_matching")
    save(f"{pre}/agora", agora(r, [f"wildwood:{pre}/way_{w}" for w in ("sacred", "market", "civic", "athletic")]))
    pool(f"{pre}/agora", [(f"{pre}/agora", 1)])
    # aldea (kome)
    vh = f"wildwood:{pre}/village_houses"
    save(f"{pre}/village_lane", street(PATH, 17, [(4, "north", vh), (4, "south", vh), (12, "north", vh), (12, "south", vh)]))
    pool(f"{pre}/village_lane", [(f"{pre}/village_lane", 1)], "terrain_matching")
    save(f"{pre}/village_square", village_square(r, f"wildwood:{pre}/village_lane"))
    pool(f"{pre}/village_square", [(f"{pre}/village_square", 1)])
    structure(f"greek_{name}", f"{pre}/agora", r["biomes"])
    structure(f"greek_{name}_village", f"{pre}/village_square", r["biomes"], size=3, distance=80)


SWAPS = {"white_concrete": "diorite", "stone_bricks": "mossy_stone_bricks", "smooth_quartz": "calcite",
         "cobblestone": "mossy_cobblestone", "packed_mud": "coarse_dirt", "quartz_pillar": "diorite"}
DEBRIS = ("cobblestone_slab", "diorite_slab", "dead_bush", "cobblestone")


def build_ruins():
    r = dict(REGIONS["attica"], name="attica")
    pre = "greek/ruins"
    pieces = {"house": (courtyard_house(r, 15, "citizen"), 3), "house_poor": (house_poor(r), 3),
              "farm": (farm(r), 1), "monument": (monument(r), 1), "temple": (temple(r), 1),
              "sanctuary": (tholos(r), 1), "stoa": (stoa(r), 1)}
    for i, (n, (piece, _)) in enumerate(pieces.items()):
        save(f"{pre}/{n}", ruin(piece, 500 + i, SWAPS, DEBRIS, 0.45))
    pool(f"{pre}/buildings", [(f"{pre}/{n}", w) for n, (_, w) in pieces.items()])
    b = f"wildwood:{pre}/buildings"
    save(f"{pre}/lane", ruin(street(PATH, 17, [(4, "north", b), (12, "south", b)]), 7, {}, DEBRIS, 0))
    pool(f"{pre}/lane", [(f"{pre}/lane", 1)], "terrain_matching")
    sq = ruin(village_square(r, f"wildwood:{pre}/lane"), 9, SWAPS, DEBRIS, 0.5)
    save(f"{pre}/square", sq)
    pool(f"{pre}/square", [(f"{pre}/square", 1)])
    structure("greek_ruins", f"{pre}/square", ["minecraft:plains", "minecraft:meadow", "minecraft:savanna",
                                               "minecraft:forest"], size=3, distance=80)


def build():
    for name, cfg in REGIONS.items():
        build_region(name, cfg)
    r = dict(REGIONS["attica"], name="attica")
    save("greek/acropolis", acropolis(r)); pool("greek/acropolis", [("greek/acropolis", 1)])
    structure("greek_acropolis", "greek/acropolis", ["minecraft:windswept_hills", "minecraft:windswept_forest",
              "minecraft:meadow", "minecraft:savanna_plateau"], size=1, adapt="beard_box")
    r = dict(REGIONS["ionia"], name="ionia")
    save("greek/port", port(r)); pool("greek/port", [("greek/port", 1)])
    structure("greek_port", "greek/port", ["minecraft:beach"], size=1, height=-3)
    build_ruins()
    names = [f"greek_{n}{s}" for n in REGIONS for s in ("", "_village")]
    structure_set("greek", [(n, 3 if n.endswith("village") else 2) for n in names]
                  + [("greek_acropolis", 2), ("greek_ruins", 2)], 32, 12, 27182818)
    structure_set("greek_port", [("greek_port", 1)], 20, 8, 27182819)
    dump(f"{OWN}/tags/worldgen/structure/greek.json", {"values": [f"wildwood:{n}" for n in
         names + ["greek_acropolis", "greek_ruins", "greek_port"]]})

    loot("greek_house", [("bread", 1, 4, 10), ("apple", 1, 3, 6), ("emerald", 1, 3, 5), ("copper_ingot", 1, 4, 5),
                         ("clay_ball", 2, 6, 4), ("string", 1, 5, 4)])
    loot("greek_rich", [("emerald", 2, 7, 10), ("gold_ingot", 1, 4, 6), ("honey_bottle", 1, 2, 4), ("book", 1, 3, 6),
                        ("golden_apple", 1, 1, 1)])
    loot("greek_temple", [("gold_nugget", 3, 12, 10), ("gold_ingot", 1, 4, 6), ("honeycomb", 1, 4, 5),
                          ("candle", 1, 4, 5), ("emerald", 1, 5, 5)])
    lang({f"role.wildwood.greek.{k}": v for k, v in {
        "farmer": ("Agricultor", "Farmer"), "priest": ("Sacerdote", "Priest"), "scholar": ("Filósofo", "Philosopher"),
        "merchant": ("Comerciante", "Merchant"), "weaver": ("Tejedora", "Weaver"), "mason": ("Artesano", "Craftsman"),
        "smith": ("Broncista", "Bronzesmith"), "soldier": ("Hoplita", "Hoplite"), "armorer": ("Armero", "Armourer"),
        "archer": ("Arquero", "Archer"), "fisher": ("Pescador", "Fisher"), "cook": ("Panadero", "Baker"),
        "tanner": ("Curtidor", "Tanner"), "citizen": ("Ciudadano", "Citizen"), "child": ("Niño", "Child")}.items()})
    print("grecia ok")


if __name__ == "__main__":
    build()
