package com.gildedrose;

public class BackStagePass implements Updater {

    private static final int BACKSTAGE_PRICE_TRIPLE_LIMIT = 5;
    private static final int BACKSTAGE_PRICE_DOUBLE_LIMIT = 10;

    @Override
    public void update(Item item) {
        updateSellIn(item);
        updateBackstagePass(item);
    }

    private void updateBackstagePass(Item item) {
        if (isExpired(item)) {
            decreaseQualityToZero(item);
        } else {
            increaseQualityBy(item, getQualityChangeAmount(item));
        }

    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private boolean shouldTripleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_TRIPLE_LIMIT;
    }

    private boolean shouldDoubleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_DOUBLE_LIMIT;
    }

    private void increaseQualityBy(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private int getQualityChangeAmount(Item item) {
        if (shouldTripleQuality(item)) {
            return 3;
        }
        if (shouldDoubleQuality(item)) {
            return 2;
        }
        return 1;
    }

}
