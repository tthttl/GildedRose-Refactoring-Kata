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
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String AGED_BRIE = "Aged Brie";
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            if (!isBrie(item) && !isBackstagePass(item)) {
                if (isQualityDecreasable(item)) {
                    if (!isSulfuras(item)) {
                        decreaseQuality(item);
                    }
                }
            } else {
                if (isQualityIncreasable(item)) {
                    increaseQuality(item);

                    if (isBackstagePass(item)) {
                        if (shouldDoubleQuality(item)) {
                            if (isQualityIncreasable(item)) {
                                increaseQuality(item);
                            }
                        }

                        if (shouldTripleQuality(item)) {
                            if (isQualityIncreasable(item)) {
                                increaseQuality(item);
                            }
                        }
                    }
                }
            }

            if (!isSulfuras(item)) {
                decreaseSellIn(item);
            }

            if (isExpired(item)) {
                if (!isBrie(item)) {
                    if (!isBackstagePass(item)) {
                        if (isQualityDecreasable(item)) {
                            if (!isSulfuras(item)) {
                                decreaseQuality(item);
                            }
                        }
                    } else {
                        decreaseQualityToZero(item);
                    }
                } else {
                    if (isQualityIncreasable(item)) {
                        increaseQuality(item);
                    }
                }
            }
        }
    }

    private void decreaseQualityToZero(Item item) {
        item.quality = item.quality - item.quality;
    }

    private boolean isExpired(Item item) {
        return item.sellIn < MIN_SELL_IN;
    }

    private int decreaseSellIn(Item item) {
        return item.sellIn = item.sellIn - SELL_IN_CHANGE_AMOUNT;
    }

    private boolean shouldTripleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_TRIPLE_LIMIT;
    }

    private boolean shouldDoubleQuality(Item item) {
        return item.sellIn < BACKSTAGE_PRICE_DOUBLE_LIMIT;
    }

    private void increaseQuality(Item item) {
        item.quality = item.quality + NORMAL_QUALITY_CHANGE_AMOUNT;
    }

    private boolean isQualityIncreasable(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private int decreaseQuality(Item item) {
        return item.quality = item.quality - NORMAL_QUALITY_CHANGE_AMOUNT;
    }

    private boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private boolean isQualityDecreasable(Item item) {
        return item.quality > MIN_QUALITY;
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private boolean isBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }
}
