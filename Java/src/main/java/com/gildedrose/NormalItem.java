package com.gildedrose;

public class NormalItem implements Updater {

    @Override
    public void update(Item item) {
        updateSellin(item);
        updateNormalItem(item);
    }

    private void updateNormalItem(Item item) {
        decreaseQuality(item);
        if (isExpired(item)) {
            decreaseQuality(item);
        }
    }

}
