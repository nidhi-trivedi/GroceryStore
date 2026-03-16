package com.example.niket.grocerystore;

import com.example.niket.grocerystore.ItemsPOJO.Category_Items_POJO;

import java.util.ArrayList;

public class Commons {

    // Using reliable Unsplash images as placeholders since the Firebase bucket is not active
    private static final String IMG_ALMONDS = "https://images.unsplash.com/photo-1508815121300-c33169716f49?w=400";
    private static final String IMG_CASHEWS = "https://images.unsplash.com/photo-1536592202742-628c4e231585?w=400";
    private static final String IMG_RAISINS = "https://images.unsplash.com/photo-1563729784474-d77dbb933a9e?w=400";
    private static final String IMG_WALNUTS = "https://images.unsplash.com/photo-1552693673-1bf958298935?w=400";
    private static final String IMG_ATTA = "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=400";
    private static final String IMG_BESAN = "https://images.unsplash.com/photo-1627308595229-7830a5c91f9f?w=400";
    private static final String IMG_PULSES = "https://images.unsplash.com/photo-1585994192701-f1a505c817ee?w=400";
    private static final String IMG_RICE = "https://images.unsplash.com/photo-1586201375761-83865001e31c?w=400";
    private static final String IMG_SPICES = "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=400";

    public ArrayList<Category_Items_POJO> getDryFruitsDetails() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        Category_Items_POJO category_items_pojo1 = new Category_Items_POJO();
        category_items_pojo1.setButtonItemCount(0);
        category_items_pojo1.setCategoryName("Dry Fruits & Nuts");
        category_items_pojo1.setItemCatName("Almonds");
        category_items_pojo1.setItemImage(IMG_ALMONDS);
        category_items_pojo1.setItemMRPStrikePrice("260");
        category_items_pojo1.setItemName("Glonuts Almonds");
        category_items_pojo1.setItemPrice(220);
        category_items_pojo1.setItemWeight("200 gm");
        category_items_pojo1.setPlusMinusButton("-");
        itemDetailList.add(category_items_pojo1);

        Category_Items_POJO category_items_pojo2 = new Category_Items_POJO();
        category_items_pojo2.setButtonItemCount(0);
        category_items_pojo2.setCategoryName("Dry Fruits & Nuts");
        category_items_pojo2.setItemCatName("Cashews");
        category_items_pojo2.setItemImage(IMG_CASHEWS);
        category_items_pojo2.setItemMRPStrikePrice("350");
        category_items_pojo2.setItemName("Glonuts Cashews");
        category_items_pojo2.setItemPrice(210);
        category_items_pojo2.setItemWeight("200 gm");
        itemDetailList.add(category_items_pojo2);

        Category_Items_POJO category_items_pojo3 = new Category_Items_POJO();
        category_items_pojo3.setButtonItemCount(0);
        category_items_pojo3.setCategoryName("Dry Fruits & Nuts");
        category_items_pojo3.setItemCatName("Raisins");
        category_items_pojo3.setItemImage(IMG_RAISINS);
        category_items_pojo3.setItemMRPStrikePrice("245");
        category_items_pojo3.setItemName("Glonuts Raisins");
        category_items_pojo3.setItemPrice(99);
        category_items_pojo3.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo3);

        Category_Items_POJO category_items_pojo4 = new Category_Items_POJO();
        category_items_pojo4.setButtonItemCount(0);
        category_items_pojo4.setCategoryName("Dry Fruits & Nuts");
        category_items_pojo4.setItemCatName("Walnuts");
        category_items_pojo4.setItemImage(IMG_WALNUTS);
        category_items_pojo4.setItemMRPStrikePrice("169");
        category_items_pojo4.setItemName("Glonuts walnuts");
        category_items_pojo4.setItemPrice(87);
        category_items_pojo4.setItemWeight("200 gm");
        itemDetailList.add(category_items_pojo4);

        return itemDetailList;
    }

    public ArrayList<Category_Items_POJO> getAtaAndOtherFlours() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        Category_Items_POJO category_items_pojo1 = new Category_Items_POJO();
        category_items_pojo1.setButtonItemCount(0);
        category_items_pojo1.setCategoryName("Atta and Other Flours");
        category_items_pojo1.setItemCatName("Atta");
        category_items_pojo1.setItemImage(IMG_ATTA);
        category_items_pojo1.setItemMRPStrikePrice("320");
        category_items_pojo1.setItemName("Aashirwaad Atta");
        category_items_pojo1.setItemPrice(270);
        category_items_pojo1.setItemWeight("10 kg");
        category_items_pojo1.setPlusMinusButton("-");
        itemDetailList.add(category_items_pojo1);

        Category_Items_POJO category_items_pojo2 = new Category_Items_POJO();
        category_items_pojo2.setButtonItemCount(0);
        category_items_pojo2.setCategoryName("Atta and Other Flours");
        category_items_pojo2.setItemCatName("Besan");
        category_items_pojo2.setItemImage(IMG_BESAN);
        category_items_pojo2.setItemMRPStrikePrice("55");
        category_items_pojo2.setItemName("Fortune Matar Besan");
        category_items_pojo2.setItemPrice(50);
        category_items_pojo2.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo2);

        Category_Items_POJO category_items_pojo3 = new Category_Items_POJO();
        category_items_pojo3.setButtonItemCount(0);
        category_items_pojo3.setCategoryName("Atta and Other Flours");
        category_items_pojo3.setItemCatName("Corn Flour");
        category_items_pojo3.setItemImage(IMG_ATTA);
        category_items_pojo3.setItemMRPStrikePrice("45");
        category_items_pojo3.setItemName("Kwality Corn Flour");
        category_items_pojo3.setItemPrice(30);
        category_items_pojo3.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo3);

        Category_Items_POJO category_items_pojo4 = new Category_Items_POJO();
        category_items_pojo4.setButtonItemCount(0);
        category_items_pojo4.setCategoryName("Atta and Other Flours");
        category_items_pojo4.setItemCatName("Sooji");
        category_items_pojo4.setItemImage(IMG_BESAN);
        category_items_pojo4.setItemMRPStrikePrice("30");
        category_items_pojo4.setItemName("Shakti Bhog Sooji");
        category_items_pojo4.setItemPrice(16);
        category_items_pojo4.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo4);

        return itemDetailList;
    }

    public ArrayList<Category_Items_POJO> getPulses() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        Category_Items_POJO category_items_pojo1 = new Category_Items_POJO();
        category_items_pojo1.setButtonItemCount(0);
        category_items_pojo1.setCategoryName("Pulses");
        category_items_pojo1.setItemCatName("Arhar");
        category_items_pojo1.setItemImage(IMG_PULSES);
        category_items_pojo1.setItemMRPStrikePrice("90");
        category_items_pojo1.setItemName("loose Arhar");
        category_items_pojo1.setItemPrice(60);
        category_items_pojo1.setItemWeight("1 kg");
        itemDetailList.add(category_items_pojo1);

        Category_Items_POJO category_items_pojo2 = new Category_Items_POJO();
        category_items_pojo2.setButtonItemCount(0);
        category_items_pojo2.setCategoryName("Pulses");
        category_items_pojo2.setItemCatName("Urad");
        category_items_pojo2.setItemImage(IMG_PULSES);
        category_items_pojo2.setItemMRPStrikePrice("80");
        category_items_pojo2.setItemName("loose Urad");
        category_items_pojo2.setItemPrice(39);
        category_items_pojo2.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo2);

        Category_Items_POJO category_items_pojo3 = new Category_Items_POJO();
        category_items_pojo3.setButtonItemCount(0);
        category_items_pojo3.setCategoryName("Pulses");
        category_items_pojo3.setItemCatName("kabulli chana");
        category_items_pojo3.setItemImage(IMG_PULSES);
        category_items_pojo3.setItemMRPStrikePrice("115");
        category_items_pojo3.setItemName("loose kabulli chana");
        category_items_pojo3.setItemPrice(58);
        category_items_pojo3.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo3);

        return itemDetailList;
    }

    public ArrayList<Category_Items_POJO> getRiceAndGrains() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        Category_Items_POJO category_items_pojo1 = new Category_Items_POJO();
        category_items_pojo1.setButtonItemCount(0);
        category_items_pojo1.setCategoryName("Rice & Other Grains");
        category_items_pojo1.setItemCatName("Poha");
        category_items_pojo1.setItemImage(IMG_RICE);
        category_items_pojo1.setItemMRPStrikePrice("35");
        category_items_pojo1.setItemName("Kirana King Poha");
        category_items_pojo1.setItemPrice(25);
        category_items_pojo1.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo1);

        Category_Items_POJO category_items_pojo2 = new Category_Items_POJO();
        category_items_pojo2.setButtonItemCount(0);
        category_items_pojo2.setCategoryName("Rice & Other Grains");
        category_items_pojo2.setItemCatName("Daliya");
        category_items_pojo2.setItemImage(IMG_RICE);
        category_items_pojo2.setItemMRPStrikePrice("35");
        category_items_pojo2.setItemName("loose Daaliya");
        category_items_pojo2.setItemPrice(19);
        category_items_pojo2.setItemWeight("500 gm");
        itemDetailList.add(category_items_pojo2);

        return itemDetailList;
    }

    public ArrayList<Category_Items_POJO> getSpices() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        Category_Items_POJO category_items_pojo1 = new Category_Items_POJO();
        category_items_pojo1.setButtonItemCount(0);
        category_items_pojo1.setCategoryName("Spices");
        category_items_pojo1.setItemCatName("Black Pepper");
        category_items_pojo1.setItemImage(IMG_SPICES);
        category_items_pojo1.setItemMRPStrikePrice("180");
        category_items_pojo1.setItemName("Catch Black Pepper Powder");
        category_items_pojo1.setItemPrice(126);
        category_items_pojo1.setItemWeight("100 gm");
        itemDetailList.add(category_items_pojo1);

        Category_Items_POJO category_items_pojo2 = new Category_Items_POJO();
        category_items_pojo2.setButtonItemCount(0);
        category_items_pojo2.setCategoryName("Spices");
        category_items_pojo2.setItemCatName("Garam Masala");
        category_items_pojo2.setItemImage(IMG_SPICES);
        category_items_pojo2.setItemMRPStrikePrice("90");
        category_items_pojo2.setItemName("Catch Garam Masala");
        category_items_pojo2.setItemPrice(70);
        category_items_pojo2.setItemWeight("100 gm");
        itemDetailList.add(category_items_pojo2);

        Category_Items_POJO category_items_pojo3 = new Category_Items_POJO();
        category_items_pojo3.setButtonItemCount(0);
        category_items_pojo3.setCategoryName("Spices");
        category_items_pojo3.setItemCatName("Jeera");
        category_items_pojo3.setItemImage(IMG_SPICES);
        category_items_pojo3.setItemMRPStrikePrice("150");
        category_items_pojo3.setItemName("Catch Jeera Powder");
        category_items_pojo3.setItemPrice(120);
        category_items_pojo3.setItemWeight("100 gm");
        itemDetailList.add(category_items_pojo3);

        Category_Items_POJO category_items_pojo4 = new Category_Items_POJO();
        category_items_pojo4.setButtonItemCount(0);
        category_items_pojo4.setCategoryName("Spices");
        category_items_pojo4.setItemCatName("white Pepper");
        category_items_pojo4.setItemImage(IMG_SPICES);
        category_items_pojo4.setItemMRPStrikePrice("200");
        category_items_pojo4.setItemName("Shyam white Pepper Powder");
        category_items_pojo4.setItemPrice(150);
        category_items_pojo4.setItemWeight("50 gm");
        itemDetailList.add(category_items_pojo4);

        return itemDetailList;
    }

    public ArrayList<Category_Items_POJO> getSearchData() {
        ArrayList<Category_Items_POJO> itemDetailList = new ArrayList<>();

        // Add all items from the above categories to search data...
        // For simplicity, I will re-add them here with search tags.
        itemDetailList.addAll(getDryFruitsDetails());
        itemDetailList.addAll(getAtaAndOtherFlours());
        itemDetailList.addAll(getPulses());
        itemDetailList.addAll(getRiceAndGrains());
        itemDetailList.addAll(getSpices());
        
        for (Category_Items_POJO item : itemDetailList) {
            item.setSearchItemName(item.getItemName().toLowerCase());
        }

        return itemDetailList;
    }
}
