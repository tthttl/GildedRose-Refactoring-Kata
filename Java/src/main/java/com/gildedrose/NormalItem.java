package com.gildedrose;

public class NormalItem extends Item implements Updateable, Degradable {

    public NormalItem(Item item) {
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
        decreaseQualityByOne();
        if (isItemExpired()) {
            decreaseQualityByOne();
        }
    }

    private boolean isItemExpired() {
        return sellIn < MIN_SELL_IN;
    }

    private void decreaseQualityByOne() {
        if (isQualityHigherThanMinimum()) {
            quality = quality - NOMRAL_QUALITY_CHANGE;
        }
    }

    private boolean isQualityHigherThanMinimum() {
        return quality > MIN_QUALITY;
    }

}
