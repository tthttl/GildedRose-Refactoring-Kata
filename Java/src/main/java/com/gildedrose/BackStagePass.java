package com.gildedrose;

public class BackStagePass extends Item implements Updateable, Degradable {

    private static final int BACKSTAGEPASS_INCREASE_LIMIT_2 = 10;
    private static final int BACKSTAGE_PASS_INCREASE_LIMIT_3 = 5;

    public BackStagePass(Item item) {
        super(item.name, item.sellIn, item.quality);
        degrade();
        update();
    }

    @Override
    public void degrade() {
        sellIn--;
    }

    @Override
    public void update() {
        increaseQualityByOne();

        if (shouldIncreaseQualityByTwo()) {
            increaseQualityByOne();
        }

        if (shouldIncreaseQualityByThree()) {
            increaseQualityByOne();
        }

        if (isItemExpired()) {
            decreaseQualityToZero();
        }
    }

    private boolean shouldIncreaseQualityByThree() {
        return sellIn < BACKSTAGE_PASS_INCREASE_LIMIT_3;
    }

    private boolean shouldIncreaseQualityByTwo() {
        return sellIn < BACKSTAGEPASS_INCREASE_LIMIT_2;
    }

    private void increaseQualityByOne() {
        if (isQualityLowerThanMax()) {
            quality = quality + NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isItemExpired() {
        return sellIn < MIN_SELL_IN;
    }

    private boolean isQualityLowerThanMax() {
        return quality < MAX_QUALITY;
    }

    private void decreaseQualityToZero() {
        quality = 0;
    }

}
