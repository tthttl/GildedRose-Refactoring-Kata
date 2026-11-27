package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    private static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {
        items = Arrays.stream(items).map(item -> switch (item.name) {
            case SULFURAS_HAND_OF_RAGNAROS -> new Sulfuras(item);
            case AGED_BRIE -> new AgedBrie(item);
            case BACKSTAGE_PASS -> new BackStagePass(item);
            default -> new NormalItem(item);
        }).toArray(Item[]::new);
    }

}
