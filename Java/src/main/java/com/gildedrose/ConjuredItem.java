package com.gildedrose;

public class ConjuredItem implements Updateable {

    private static final int CUNJURED_ITEM_QUALITY_DECREASE = 2;

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        updateQuality(item);
    }

    private void decreaseSellIn(Item item) {
        item.sellIn--;
    }

    private void updateQuality(Item item) {
        decreaseQuality(item);
        if (isItemExpired(item)) {
            decreaseQuality(item);
        }
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void decreaseQuality(Item item) {
        item.quality = Math.max(MIN_QUALITY, item.quality - CUNJURED_ITEM_QUALITY_DECREASE);
    }

}
