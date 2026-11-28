package com.gildedrose;

public interface Updater {

    int SELL_IN_CHANGE_AMOUNT = 1;
    int NORMAL_QUALITY_CHANGE_AMOUNT = 1;
    int CONJURED_QUALITY_CHANGE_AMOUNT = 2;
    int MIN_QUALITY = 0;
    int MIN_SELL_IN = 0;
    int MAX_QUALITY = 50;

    void update(Item item);

    default void updateSellIn(Item item) {
        item.sellIn = item.sellIn - SELL_IN_CHANGE_AMOUNT;
    }

    default boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    default boolean isQualityIncreasable(Item item) {
        return item.quality < MAX_QUALITY;
    }

}
