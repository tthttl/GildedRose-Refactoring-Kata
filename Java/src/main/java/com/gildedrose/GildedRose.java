package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    private static final int BACKSTAGEPASS_INCREASE_LIMIT_2 = 10;
    private static final int BACKSTAGE_PASS_INCREASE_LIMIT_3 = 5;
    private static final int MAX_QUALITY = 50;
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

        /*
         * item = Arrays.stream(item).map(item -> switch (item.name) {
         * default -> item;
         * }).toArray(Item[]::new);
         */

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
            updateBrieQuality(item);
            return;
        }

        if (isBackstagePass(item)) {
            updateBackstagePassQuality(item);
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

    private void updateBackstagePassQuality(Item item) {
        increaseQualityByOne(item);

        if (shouldIncreaseQualityByTwo(item)) {
            increaseQualityByOne(item);
        }

        if (shouldIncreaseQualityByThree(item)) {
            increaseQualityByOne(item);
        }

        if (isItemExpired(item)) {
            decreaseQualityToZero(item);
        }
    }

    private void updateBrieQuality(Item item) {
        if (isItemExpired(item)) {
            increaseQualityByOne(item);
        }
        increaseQualityByOne(item);
    }

    private void decreaseSellIn(Item item) {
        if (!isSulfuras(item)) {
            item.sellIn = item.sellIn - NOMRAL_DEGRADATION;
        }
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private boolean shouldIncreaseQualityByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_INCREASE_LIMIT_3;
    }

    private boolean shouldIncreaseQualityByTwo(Item item) {
        return item.sellIn < BACKSTAGEPASS_INCREASE_LIMIT_2;
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private void increaseQualityByOne(Item item) {
        if (isQualityLowerThanMax(item)) {
            item.quality = item.quality + NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isQualityLowerThanMax(Item item) {
        return item.quality < MAX_QUALITY;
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
