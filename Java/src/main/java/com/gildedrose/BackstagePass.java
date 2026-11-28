package com.gildedrose;

public class BackstagePass implements Updater {

    int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2 = 10;
    int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3 = 5;

    @Override
    public void update(Item item) {
        updateSellin(item);
        updateBackstagePass(item);
    }

    private void updateBackstagePass(Item item) {
        if (isExpired(item)) {
            decreaseQualityToZero(item);
        } else {
            increaseQualityBy(item, calculateAmount(item));
        }
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private int calculateAmount(Item item) {
        if (shouldQualityIncreaseByThree(item)) {
            return 3; // not really a magic number :)
        }
        if (shouldQualityIncreaseByTwo(item)) {
            return 2;
        }
        return 1;

    }

    private boolean shouldQualityIncreaseByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3;
    }

    private boolean shouldQualityIncreaseByTwo(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2;
    }

    private void increaseQualityBy(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);

    }

}
