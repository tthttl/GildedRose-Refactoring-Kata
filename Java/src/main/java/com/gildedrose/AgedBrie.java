package com.gildedrose;

public class AgedBrie implements Updater {

    @Override
    public void update(Item item) {
        updateSellIn(item);
        updateQuality(item);
    }

    private void updateQuality(Item item) {
        increaseQuality(item);
        if (isExpired(item)) {
            increaseQuality(item);
        }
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
