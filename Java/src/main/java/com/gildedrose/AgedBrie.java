package com.gildedrose;

public class AgedBrie extends Item implements Updateable, Degradable {

    private static final int MAX_QUALITY = 50;

    public AgedBrie(Item item) {
        super(item.name, item.sellIn, item.quality);
        update();
        degrade();
    }

    @Override
    public void update() {
        if (quality < MAX_QUALITY) {
            quality++;
        }
    }

    @Override
    public void degrade() {
        sellIn--;
    }

}
