package com.gildedrose;

public class BackStagePass implements Updateable {

    private static final int BACKSTAGEPASS_INCREASE_LIMIT_2 = 10;
    private static final int BACKSTAGE_PASS_INCREASE_LIMIT_3 = 5;

    @Override
    public void update(Item item) {
        decreaseSellIn(item);
        updateQuality(item);
    }

    private void decreaseSellIn(Item item) {
        item.sellIn--;
    }

    private void updateQuality(Item item) {
        if (isItemExpired(item)) {
            decreaseQualityToZero(item);
        } else {
            increaseQuality(item, getIncreaseAmount(item));
        }

    }

    private boolean shouldIncreaseQualityByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_INCREASE_LIMIT_3;
    }

    private boolean shouldIncreaseQualityByTwo(Item item) {
        return item.sellIn < BACKSTAGEPASS_INCREASE_LIMIT_2;
    }

    private void increaseQuality(Item item, int increaseAmount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + increaseAmount);
    }

    private int getIncreaseAmount(Item item) {
        if (shouldIncreaseQualityByThree(item))
            return 3;
        if (shouldIncreaseQualityByTwo(item))
            return 2;
        return 1;
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = 0;
    }

}
