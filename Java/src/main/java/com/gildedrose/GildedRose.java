package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    private static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final int NOMRAL_QUALITY_CHANGE = 1;
    private static final int NOMRAL_DEGRADATION = 1;
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {

        items = Arrays.stream(items).map(item -> switch (item.name) {
            case SULFURAS_HAND_OF_RAGNAROS -> new Sulfuras(item);
            case AGED_BRIE -> new AgedBrie(item);
            case BACKSTAGE_PASS -> new BackStagePass(item);
            default -> item;
        }).toArray(Item[]::new);

        for (Item item : this.items) {
            decreaseSellIn(item);
            updateQuality(item);
        }
    }

    private void updateQuality(Item item) {
        if (isSulfuras(item)) {
            return;
        }

        if (isBrie(item)) {
            return;
        }

        if (isBackstagePass(item)) {
            return;
        }

        updateNormalItemQuality(item);
    }

    private void updateNormalItemQuality(Item item) {
        decreaseQualityByOne(item);

        if (isItemExpired(item)) {
            decreaseQualityByOne(item);
        }
    }

    private void decreaseSellIn(Item item) {
        if (!isSulfuras(item) && !isBrie(item) && !isBackstagePass(item)) {
            item.sellIn = item.sellIn - NOMRAL_DEGRADATION;
        }
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private void decreaseQualityByOne(Item item) {
        if (isQualityHigherThanMinimum(item)) {
            item.quality = item.quality - NOMRAL_QUALITY_CHANGE;
        }

    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS_HAND_OF_RAGNAROS);
    }

    private boolean isQualityHigherThanMinimum(Item item) {
        return item.quality > MIN_QUALITY;
    }

    private boolean isBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }
}
