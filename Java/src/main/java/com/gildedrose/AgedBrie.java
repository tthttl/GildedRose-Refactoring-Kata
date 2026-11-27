package com.gildedrose;

public class AgedBrie extends Item implements Updateable, Degradable {
    public AgedBrie(Item item) {
        super(item.name, item.sellIn, item.quality);
        degrade();
        update();
    }

    @Override
    public void update() {
        if (isItemExpired()) {
            increaseQualityByOne();
        }
        increaseQualityByOne();
    }

    @Override
    public void degrade() {
        sellIn--;
    }

    private boolean isItemExpired() {
        return sellIn < MIN_SELL_IN;
    }

    private void increaseQualityByOne() {
        if (isQualityLowerThanMax()) {
            quality = quality + NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isQualityLowerThanMax() {
        return quality < MAX_QUALITY;
    }

}
