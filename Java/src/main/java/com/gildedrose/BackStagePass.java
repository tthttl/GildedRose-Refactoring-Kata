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
        increaseQuality(item);

        if (shouldDoubleQuality(item)) {
            increaseQuality(item);
        }

        if (shouldTripleQuality(item)) {
            increaseQuality(item);
        }

        if (isExpired(item)) {
            decreaseQualityToZero(item);
        }
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private int updateSellIn(Item item) {
        return item.sellIn = item.sellIn - SELL_IN_CHANGE_AMOUNT;
    }

    private boolean shouldTripleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_TRIPLE_LIMIT;
    }

    private boolean shouldDoubleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_DOUBLE_LIMIT;
    }

    private void increaseQuality(Item item) {
        if (isQualityIncreasable(item)) {
            item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;
        }
    }

    private boolean isQualityIncreasable(Item item) {
        return item.quality < MAX_QUALITY;
    }

}
