package com.gildedrose;

public interface Updater {

    int SELL_IN_CHANGE = 1;
    int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2 = 10;
    int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3 = 5;
    int MAX_QUALITY = 50;
    int NORMAL_QUALITY_CHANGE = 1;
    int MIN_QUALITY = 0;
    int MIN_SELL_IN = 0;

    void update(Item item);

    default void decreaseQuality(Item item) {

        item.quality = Math.max(MIN_QUALITY, item.quality - NORMAL_QUALITY_CHANGE);

    }

    default void increaseQuality(Item item) {
        item.quality = Math.min(MAX_QUALITY, item.quality + NORMAL_QUALITY_CHANGE);

    }

    default boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    default void updateSellin(Item item) {
        item.sellIn = item.sellIn - SELL_IN_CHANGE;
    }

}
