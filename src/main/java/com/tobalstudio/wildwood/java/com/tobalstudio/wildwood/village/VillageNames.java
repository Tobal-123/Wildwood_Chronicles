package com.tobalstudio.wildwood.village;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.saveddata.SavedData;

/** One invented, never repeated name per criollo village, saved with the world. */
public class VillageNames extends SavedData {
    private static final String[] FIRST = {"San Aurelio", "Santa Lumbre", "Villa Quietud", "Puerto Greda",
            "San Baldomero", "Santa Eulalia", "Villa Espinillo", "Fuerte Neblina", "San Casimiro", "Santa Rosaura",
            "Villa Molle", "Paso Calizo", "San Fermín", "Santa Brígida", "Villa Totoral", "Alto Sereno"};
    private static final String[] LAST = {"del Arrayán", "de la Quebrada", "del Estero", "de los Álamos",
            "del Roble Viejo", "de las Tejas", "del Vado", "de la Loma", "del Boldo", "de las Piedras",
            "del Humedal", "de la Vertiente"};

    private final CompoundTag names = new CompoundTag();

    private static VillageNames load(CompoundTag tag) {
        VillageNames data = new VillageNames();
        data.names.merge(tag.getCompound("names"));
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        tag.put("names", names.copy());
        return tag;
    }

    public static String nameFor(ServerLevel level, long village, RandomSource random) {
        VillageNames data = level.getServer().overworld().getDataStorage()
                .computeIfAbsent(VillageNames::load, VillageNames::new, "wildwood_village_names");
        String key = level.dimension().location() + "/" + village;
        if (!data.names.contains(key)) {
            int total = FIRST.length * LAST.length;
            int start = random.nextInt(total);
            String name = null;
            for (int i = 0; i < total && name == null; i++) {
                int n = (start + i) % total;
                String candidate = FIRST[n % FIRST.length] + " " + LAST[n / FIRST.length];
                if (!data.names.getAllKeys().stream().anyMatch(k -> data.names.getString(k).equals(candidate))) {
                    name = candidate;
                }
            }
            // after every combination is used, number them so they stay unique
            data.names.putString(key, name != null ? name
                    : FIRST[start % FIRST.length] + " " + (data.names.size() + 1));
            data.setDirty();
        }
        return data.names.getString(key);
    }
}
