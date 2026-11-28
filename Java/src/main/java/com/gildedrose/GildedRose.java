package com.gildedrose;

import java.util.Arrays;
import java.util.Map;

class GildedRose {
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String CONJURED_ITEM = "Conjured";
    Item[] items;

    Map<String, Updater> updaterStrategy = Map.of(
            SULFURAS, new Sulfuras(),
            AGED_BRIE, new AgedBrie(),
            BACKSTAGE_PASS, new BackStagePass(),
            CONJURED_ITEM, new ConjuredItem());

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {
        Arrays.stream(items).forEach(item -> updaterStrategy.getOrDefault(item.name, new NormalItem()).update(item));
    }

}
