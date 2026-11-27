package com.gildedrose;

import java.util.Arrays;

class GildedRose {
    private static final int BACKSTAGEPASS_INCREASE_LIMIT_2 = 10;
    private static final int BACKSTAGE_PASS_INCREASE_LIMIT_3 = 5;
    private static final int MAX_QUALITY = 50;
    private static final String SULFURAS_HAND_OF_RAGNAROS = "Sulfuras, Hand of Ragnaros";
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final int MIN_QUALITY = 0;
    private static final int MIN_SELL_IN = 0;
    private static final int NOMRAL_QUALITY_CHANGE = 1;
    private static final int NOMRAL_DEGRADATION = 1;
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void passTimeForItem() {

        /*
         * items = Arrays.stream(items).map(item -> switch (item.name) {
         * default -> item;
         * }).toArray(Item[]::new);
         */

        for (int i = 0; i < items.length; i++) {
            decreaseSellIn(i);
            updateQuality(i);
        }
    }

    private void updateQuality(int i) {

        if (!isBrie(i) && !isBackstagePass(i)) {
            if (isQualityHigherThanMinimum(i)) {
                if (!isSulfuras(i)) {
                    decreaseQualityByOne(i);
                }
            }
        } else {
            if (isQualityLowerThanMax(i)) {
                increaseQualityByOne(i);

                if (isBackstagePass(i)) {
                    if (shouldIncreaseQualityByTwo(i)) {
                        if (isQualityLowerThanMax(i)) {
                            increaseQualityByOne(i);
                        }
                    }

                    if (shouldIncreaseQualityByThree(i)) {
                        if (isQualityLowerThanMax(i)) {
                            increaseQualityByOne(i);
                        }
                    }
                }
            }
        }

        if (isItemExpired(i)) {
            if (isBrie(i)) {
                if (isQualityLowerThanMax(i)) {
                    increaseQualityByOne(i);
                }
            }

            if (!isBrie(i)) {
                if (!isBackstagePass(i)) {
                    if (isQualityHigherThanMinimum(i)) {
                        if (!isSulfuras(i)) {
                            decreaseQualityByOne(i);
                        }
                    }
                } else {
                    decreaseQualityToZero(i);
                }
            }
        }
    }

    private void decreaseSellIn(int i) {
        if (!isSulfuras(i)) {
            items[i].sellIn = items[i].sellIn - NOMRAL_DEGRADATION;
        }
    }

    private boolean isItemExpired(int i) {
        return items[i].sellIn < MIN_SELL_IN;
    }

    private boolean shouldIncreaseQualityByThree(int i) {
        return items[i].sellIn < BACKSTAGE_PASS_INCREASE_LIMIT_3;
    }

    private boolean shouldIncreaseQualityByTwo(int i) {
        return items[i].sellIn < BACKSTAGEPASS_INCREASE_LIMIT_2;
    }

    private boolean isBackstagePass(int i) {
        return items[i].name.equals(BACKSTAGE_PASS);
    }

    private void decreaseQualityToZero(int i) {
        items[i].quality = items[i].quality - items[i].quality;
    }

    private void increaseQualityByOne(int i) {
        items[i].quality = items[i].quality + NOMRAL_QUALITY_CHANGE;
    }

    private boolean isQualityLowerThanMax(int i) {
        return items[i].quality < MAX_QUALITY;
    }

    private void decreaseQualityByOne(int i) {
        items[i].quality = items[i].quality - NOMRAL_QUALITY_CHANGE;
    }

    private boolean isSulfuras(int i) {
        return items[i].name.equals(SULFURAS_HAND_OF_RAGNAROS);
    }

    private boolean isQualityHigherThanMinimum(int i) {
        return items[i].quality > MIN_QUALITY;
    }

    private boolean isBrie(int i) {
        return items[i].name.equals(AGED_BRIE);
    }
}
