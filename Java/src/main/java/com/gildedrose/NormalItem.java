package com.gildedrose;

public class NormalItem implements Updateable {

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        updateQuality(item);
    }

    private void decreaseSellIn(Item item) {
        item.sellIn--;
    }

    private void updateQuality(Item item) {
        decreaseQualityByOne(item);
        if (isItemExpired(item)) {
            decreaseQualityByOne(item);
        }
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void decreaseQualityByOne(Item item) {
        if (isQualityHigherThanMinimum(item)) {
            item.quality = item.quality - NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isQualityHigherThanMinimum(Item item) {
        return item.quality > MIN_QUALITY;
    }

}
