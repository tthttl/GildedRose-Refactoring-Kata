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
            if (!isBrie(item)
                    && !isBackstagePass(item)) {
                if (isQualityDecreasable(item)) {
                    if (!isSulfuras(item)) {
                        decreaseQuality(item);
                    }
                }
            } else {
                if (isQualityIncreasable(item)) {
                    increaseQuality(item);

                    if (isBackstagePass(item)) {
                        if (shouldQualityIncreaseByTwo(item)) {
                            if (isQualityIncreasable(item)) {
                                increaseQuality(item);
                            }
                        }

                        if (shouldQualityIncreaseByThree(item)) {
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

    private void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - SELL_IN_CHANGE;
    }

    private boolean shouldQualityIncreaseByThree(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_3;
    }

    private boolean shouldQualityIncreaseByTwo(Item item) {
        return item.sellIn < BACKSTAGE_PASS_QUALITY_CHANGE_LIMIT_2;
    }

    private void increaseQuality(Item item) {
        item.quality = item.quality + NORMAL_QUALITY_CHANGE;
    }

    private boolean isQualityIncreasable(Item item) {
        return item.quality < MAX_QUALITY;
    }

    private void decreaseQuality(Item item) {
        item.quality = item.quality - NORMAL_QUALITY_CHANGE;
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
