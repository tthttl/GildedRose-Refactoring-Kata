package com.gildedrose;

public class NormalItem extends Item implements Updateable, Degradable {

    public NormalItem(Item item) {
        super(item.name, item.sellIn, item.quality);
    }

    @Override
    public void update() {
        if (isQualityDecreaseable()) {
            if (isItemExpired()) {
                quality -= 2;
            } else {
                quality--;
            }
        }
    }

    @Override
    public void degrade() {
        sellIn--;
    }

    private boolean isQualityDecreaseable() {
        return quality > 0;
    }

    private boolean isItemExpired() {
        return sellIn < 0;
    }

}
