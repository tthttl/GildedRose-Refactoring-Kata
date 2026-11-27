package com.gildedrose;

public interface Updateable {

    int MIN_QUALITY = 0;
    int MAX_QUALITY = 50;
    int NOMRAL_QUALITY_CHANGE = 1;
    int MIN_SELL_IN = 0;

    void update(Item item);

}
