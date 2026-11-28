package com.gildedrose;

class GildedRose {
    private static final int NORMAL_QUALITY_CHANGE_AMOUNT = 1;
    private static final int SELL_IN_CHANGE_AMOUNT = 1;
    private static final int BACKSTAGE_PRICE_TRIPLE_LIMIT = 6;
    private static final int BACKSTAGE_PRICE_DOUBLE_LIMIT = 11;
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final int MAX_QUALITY = 50;
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (!item.name.equals(AGED_BRIE)
                    && !item.name.equals(BACKSTAGE_PASSES)) {
                if (item.quality > MIN_QUALITY) {
                    if (!item.name.equals(SULFURAS)) {
                        item.quality = item.quality - NORMAL_QUALITY_CHANGE_AMOUNT;
                    }
                }
            } else {
                if (item.quality < MAX_QUALITY) {
                    item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;

                    if (item.name.equals(BACKSTAGE_PASSES)) {
                        if (item.sellIn < BACKSTAGE_PRICE_DOUBLE_LIMIT) {
                            if (item.quality < MAX_QUALITY) {
                                item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;
                            }
                        }

                        if (item.sellIn < BACKSTAGE_PRICE_TRIPLE_LIMIT) {
                            if (item.quality < MAX_QUALITY) {
                                item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;
                            }
                        }
                    }
                }
            }

            if (!item.name.equals(SULFURAS)) {
                item.sellIn = item.sellIn - SELL_IN_CHANGE_AMOUNT;
            }

            if (item.sellIn < MIN_SELL_IN) {
                if (!item.name.equals(AGED_BRIE)) {
                    if (!item.name.equals(BACKSTAGE_PASSES)) {
                        if (item.quality > MIN_QUALITY) {
                            if (!item.name.equals(SULFURAS)) {
                                item.quality = item.quality - NORMAL_QUALITY_CHANGE_AMOUNT;
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (item.quality < MAX_QUALITY) {
                        item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;
                    }
                }
            }
        }
    }
}
