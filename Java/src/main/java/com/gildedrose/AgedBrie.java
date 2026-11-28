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
        item.quality = Math.min(MAX_QUALITY, item.quality + NORMAL_QUALITY_CHANGE_AMOUNT);
    }

}
