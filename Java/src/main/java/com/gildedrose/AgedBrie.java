package com.gildedrose;

public class AgedBrie implements Updater {

    @Override
    public void update(Item item) {
        updateSellin(item);
        updateBrie(item);
    }

    private void updateBrie(Item item) {
        increaseQuality(item);
        if (isExpired(item)) {
            increaseQuality(item);
        }
    }

}
