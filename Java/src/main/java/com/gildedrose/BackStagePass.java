package com.gildedrose;

public class BackStagePass implements Updater {

    private static final int BACKSTAGE_PRICE_TRIPLE_LIMIT = 5;
    private static final int BACKSTAGE_PRICE_DOUBLE_LIMIT = 10;
    private static final int QUALITY_CHANGE_3 = 3;
    private static final int QUALITY_CHANGE_2 = 2;
    private static final int QUALITY_CHANGE_1 = 1;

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
            return QUALITY_CHANGE_3;
        }
        if (shouldDoubleQuality(item)) {
            return QUALITY_CHANGE_2;
        }
        return QUALITY_CHANGE_1;
    }

}
