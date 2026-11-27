package com.gildedrose;

import java.util.Arrays;
import java.util.Map;

class GildedRose {
    private static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED_MANA_CAKE = "Conjured Mana Cake";

    Item[] items;
    Map<String, Updateable> updateableStrategy = Map.of(
            AGED_BRIE, new AgedBrie(),
            BACKSTAGE_PASS, new BackStagePass(),
            SULFURAS_HAND_OF_RAGNAROS, new Sulfuras(),
            CONJURED_MANA_CAKE, new ConjuredItem());

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {
        Arrays.stream(items).forEach(item -> updateableStrategy.getOrDefault(item.name, new NormalItem()).update(item));
    }

}
