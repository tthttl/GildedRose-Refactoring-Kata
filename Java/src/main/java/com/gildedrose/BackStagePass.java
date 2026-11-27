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
        increaseQualityByOne(item);

        if (shouldIncreaseQualityByTwo(item)) {
            increaseQualityByOne(item);
        }

        if (shouldIncreaseQualityByThree(item)) {
            increaseQualityByOne(item);
        }

        if (isItemExpired(item)) {
            decreaseQualityToZero(item);
        }
    }

    private boolean shouldIncreaseQualityByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_INCREASE_LIMIT_3;
    }

    private boolean shouldIncreaseQualityByTwo(Item item) {
        return item.sellIn < BACKSTAGEPASS_INCREASE_LIMIT_2;
    }

    private void increaseQualityByOne(Item item) {
        if (isQualityLowerThanMax(item)) {
            item.quality = item.quality + NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isItemExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private boolean isQualityLowerThanMax(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = 0;
    }

}
