package com.gildedrose;

import java.util.Arrays;
import java.util.Map;

class GildedRose {
    private static final int SELL_IN_CHANGE = 1;
    private static final int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2 = 10;
    private static final int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3 = 5;
    private static final int MAX_QUALITY = 50;
    private static final int NORMAL_QUALITY_CHANGE = 1;
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    Item[] items;

    Map<String, Updater> updaterStrategy = Map.of(SULFURAS, new Sulfuras(), AGED_BRIE, new AgedBrie());

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {

        Arrays.stream(items).filter(item -> updaterStrategy.containsKey(item.name))
                .forEach(item -> updaterStrategy.get(item.name).update(item));

        for (Item item : items) {
            updateSellIn(item);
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
            updateBackstagePass(item);
            return;
        }

        updateNormalItem(item);
    }

    private void updateBrie(Item item) {
        increaseQuality(item);
        if (isExpired(item)) {
            increaseQuality(item);
        }
    }

    private void updateBackstagePass(Item item) {
        if (isExpired(item)) {
            decreaseQualityToZero(item);
        } else {
            increaseQualityBy(item, calculateAmount(item));
        }
    }

    private void updateNormalItem(Item item) {
        decreaseQuality(item);
        if (isExpired(item)) {
            decreaseQuality(item);
        }
    }

    private void updateSellIn(Item item) {
        if (!isSulfuras(item) && !isBrie(item)) {
            decreaseSellIn(item);
        }
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - SELL_IN_CHANGE;
    }

    private boolean shouldQualityIncreaseByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3;
    }

    private boolean shouldQualityIncreaseByTwo(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2;
    }

    private void increaseQuality(Item item) {
        item.quality = Math.min(MAX_QUALITY, item.quality + NORMAL_QUALITY_CHANGE);

    }

    private void increaseQualityBy(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);

    }

    private int calculateAmount(Item item) {
        if (shouldQualityIncreaseByThree(item)) {
            return 3;
        }
        if (shouldQualityIncreaseByTwo(item)) {
            return 2;
        }
        return 1;

    }

    private void decreaseQuality(Item item) {

        item.quality = Math.max(MIN_QUALITY, item.quality - NORMAL_QUALITY_CHANGE);

    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private boolean isBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }
}
