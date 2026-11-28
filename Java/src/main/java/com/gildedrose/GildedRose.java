package com.gildedrose;

class GildedRose {
    private static final int SELL_IN_CHANGE = 1;
    private static final int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2 = 11;
    private static final int BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3 = 6;
    private static final int MAX_QUALITY = 50;
    private static final int NORMAL_QUALITY_CHANGE = 1;
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (!item.name.equals(AGED_BRIE)
                    && !item.name.equals(BACKSTAGE_PASS)) {
                if (item.quality > MIN_QUALITY) {
                    if (!item.name.equals(SULFURAS)) {
                        item.quality = item.quality - NORMAL_QUALITY_CHANGE;
                    }
                }
            } else {
                if (item.quality < MAX_QUALITY) {
                    item.quality = item.quality + NORMAL_QUALITY_CHANGE;

                    if (item.name.equals(BACKSTAGE_PASS)) {
                        if (item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2) {
                            if (item.quality < MAX_QUALITY) {
                                item.quality = item.quality + NORMAL_QUALITY_CHANGE;
                            }
                        }

                        if (item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3) {
                            if (item.quality < MAX_QUALITY) {
                                item.quality = item.quality + NORMAL_QUALITY_CHANGE;
                            }
                        }
                    }
                }
            }

            if (!item.name.equals(SULFURAS)) {
                item.sellIn = item.sellIn - SELL_IN_CHANGE;
            }

            if (item.sellIn < MIN_SELL_IN) {
                if (!item.name.equals(AGED_BRIE)) {
                    if (!item.name.equals(BACKSTAGE_PASS)) {
                        if (item.quality > MIN_QUALITY) {
                            if (!item.name.equals(SULFURAS)) {
                                item.quality = item.quality - NORMAL_QUALITY_CHANGE;
                            }
                        }
                    } else {
                        item.quality = item.quality - item.quality;
                    }
                } else {
                    if (item.quality < MAX_QUALITY) {
                        item.quality = item.quality + NORMAL_QUALITY_CHANGE;
                    }
                }
            }
        }
    }
}
