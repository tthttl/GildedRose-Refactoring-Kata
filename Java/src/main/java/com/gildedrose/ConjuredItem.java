package com.gildedrose;

public class ConjuredItem implements Updater {

    private static final int CONJURED_QUALITY_CHANGE = 2;

    @Override
    public void update(Item item) {
        updateSellin(item);
        updateNormalItem(item);
    }

    private void updateNormalItem(Item item) {
        decreaseQualityByTwo(item);
        if (isExpired(item)) {
            decreaseQualityByTwo(item);
        }
    }

    private void decreaseQualityByTwo(Item item) {

        item.quality = Math.max(MIN_QUALITY, item.quality - CONJURED_QUALITY_CHANGE);

    }

}
