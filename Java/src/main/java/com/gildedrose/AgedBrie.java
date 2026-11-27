package com.gildedrose;

public class AgedBrie implements Updateable {

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        updateQuality(item);
    }

    private void updateQuality(Item item) {
        if (isItemExpired(item)) {
            increaseQualityByOne(item);
        }
        increaseQualityByOne(item);
    }

    public void decreaseSellIn(Item item) {
        item.sellIn--;
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void increaseQualityByOne(Item item) {
        if (isQualityLowerThanMax(item)) {
            item.quality = item.quality + NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isQualityLowerThanMax(Item item) {
        return item.quality < MAX_QUALITY;
    }

}
