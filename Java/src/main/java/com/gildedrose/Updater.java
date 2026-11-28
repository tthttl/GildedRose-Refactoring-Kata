package com.gildedrose;

public interface Updater {

    int SELL_IN_CHANGE_AMOUNT = 1;
    int NORMAL_QUALITY_CHANGE_AMOUNT = 1;
    int MIN_QUALITY = 0;
    int MIN_SELL_IN = 0;
    int MAX_QUALITY = 50;

    void update(Item item);

}
