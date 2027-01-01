package com.tobalstudio.wildwood.culture;

import net.minecraft.world.entity.npc.VillagerDataHolder;

/** What the renderer needs to dress a villager, alive or zombified. */
public interface Cultured extends VillagerDataHolder {
    String region();

    int variant();

    default String culture() {
        return region().substring(0, region().indexOf('_'));
    }
}
