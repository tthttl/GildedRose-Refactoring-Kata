package com.gildedrose;

public class NormalItem implements Updater {

    @Override
    public void update(Item item) {
        updateSellIn(item);
        updateQuality(item);
    }

    private void updateQuality(Item item) {
        decreaseQuality(item);

        if (isExpired(item)) {
            decreaseQuality(item);
        }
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
