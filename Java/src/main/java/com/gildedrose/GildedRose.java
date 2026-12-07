package com.gildedrose;

class GildedRose {
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_FIRST_THRESHOLD_DAYS = 11;
    private static final int BACKSTAGE_SECOND_THRESHOLD_DAYS = 6;
    private static final int EXPIRED_SELL_IN_THRESHOLD = 0;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    private void updateItem(Item item) {
        if (item.name.equals(AGED_BRIE)) {
            updateAgedBrie(item);
        } else if (item.name.equals(BACKSTAGE_PASS)) {
            updateBackstagePass(item);
        } else if (item.name.equals(SULFURAS)) {
            // Sulfuras never alters in quality or sellIn
        } else {
            updateStandardItem(item);
        }
    }

    private void updateStandardItem(Item item) {
        decreaseQuality(item);
        decrementSellIn(item);

        if (item.sellIn < EXPIRED_SELL_IN_THRESHOLD) {
            decreaseQuality(item);
        }
    }

    private void updateAgedBrie(Item item) {
        increaseQuality(item);
        decrementSellIn(item);

        if (item.sellIn < EXPIRED_SELL_IN_THRESHOLD) {
            increaseQuality(item);
        }
    }

    private void updateBackstagePass(Item item) {
        increaseQuality(item);

        if (item.sellIn < BACKSTAGE_FIRST_THRESHOLD_DAYS) {
            increaseQuality(item);
        }

        if (item.sellIn < BACKSTAGE_SECOND_THRESHOLD_DAYS) {
            increaseQuality(item);
        }

        decrementSellIn(item);

        if (item.sellIn < EXPIRED_SELL_IN_THRESHOLD) {
            item.quality = MIN_QUALITY;
        }
    }

    private void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }

    private void decreaseQuality(Item item) {
        if (item.quality > MIN_QUALITY) {
            item.quality = item.quality - 1;
        }
    }

    private void decrementSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }
}