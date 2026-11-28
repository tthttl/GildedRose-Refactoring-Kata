package com.gildedrose;

public class ConjuredItem implements Updater {

    @Override
    public void update(Item item) {
        updateSellIn(item);
        updateQuality(item);
    }

    private void updateQuality(Item item) {
        decreaseQuality(item);
        decreaseQuality(item);

        if (isExpired(item)) {
            decreaseQuality(item);
            decreaseQuality(item);
        }
    }

    private int updateSellIn(Item item) {
        return item.sellIn = item.sellIn - SELL_IN_CHANGE_AMOUNT;
    }

    private boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void decreaseQuality(Item item) {
        if (isQualityDecreasable(item)) {
            item.quality = item.quality - NORMAL_QUALITY_CHANGE_AMOUNT;
        }
    }

    private boolean isQualityDecreasable(Item item) {
        return item.quality > MIN_QUALITY;
    }

}
