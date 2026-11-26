package com.example.foodiefood.utils;

import com.example.foodiefood.R;
import com.example.foodiefood.models.FoodItem;

import java.util.ArrayList;
import java.util.List;

public class FoodRepository {

    public static List<FoodItem> getFoodItemsByCategory(String category) {
        List<FoodItem> list = new ArrayList<>();
        switch (category) {
            case "Pizza":
                list.add(new FoodItem("p1", "Margherita Pizza", "Pizza", "Freshly baked with extra mozzarella cheese and fresh basil", 199.0, 4.8, R.drawable.img_pizza));
                list.add(new FoodItem("p2", "Farmhouse Pizza", "Pizza", "Loaded with crisp bell peppers, mushrooms, corn, and tomatoes", 249.0, 4.7, R.drawable.img_pizza));
                list.add(new FoodItem("p3", "Paneer Tikka Pizza", "Pizza", "Spicy tandoori paneer chunks with onions and capsicum", 299.0, 4.9, R.drawable.img_pizza));
                break;
            case "Burger":
                list.add(new FoodItem("b1", "Aloo Tikki Burger", "Burger", "Crispy potato patty with fresh lettuce, onions, and creamy mayo", 99.0, 4.5, R.drawable.img_burger));
                list.add(new FoodItem("b2", "Veg Cheese Burger", "Burger", "Delicious vegetable patty loaded with a melted cheese slice", 119.0, 4.7, R.drawable.img_burger));
                list.add(new FoodItem("b3", "Paneer Burger", "Burger", "Juicy grilled paneer patty with spicy tandoori sauce", 159.0, 4.8, R.drawable.img_burger));
                break;
            case "Sandwich":
                list.add(new FoodItem("s1", "Veg Sandwich", "Sandwich", "Classic multi-layer sandwich with fresh cucumber, tomato, and butter", 69.0, 4.5, R.drawable.img_sandwich));
                list.add(new FoodItem("s2", "Veg Cheese Sandwich", "Sandwich", "Loaded with melted cheddar cheese, herbs, and veggies", 89.0, 4.7, R.drawable.img_sandwich));
                list.add(new FoodItem("s3", "Paneer Sandwich", "Sandwich", "Grilled bread stuffed with spiced grated paneer and veggies", 129.0, 4.8, R.drawable.img_sandwich));
                break;
            case "French Fries":
                list.add(new FoodItem("f1", "Classic Salted Fries", "French Fries", "Crispy golden potato fries sprinkled with sea salt", 69.0, 4.6, R.drawable.img_fries));
                list.add(new FoodItem("f2", "Peri Peri Fries", "French Fries", "Tossed in fiery spicy peri peri seasoning", 89.0, 4.7, R.drawable.img_fries));
                list.add(new FoodItem("f3", "Cheese Loaded Fries", "French Fries", "Drenched in warm melted cheese and jalapeños", 119.0, 4.8, R.drawable.img_fries));
                break;
            case "Pasta":
                list.add(new FoodItem("pas1", "White Sauce Pasta", "Pasta", "Penne tossed in rich and creamy garlic parmesan sauce", 179.0, 4.8, R.drawable.img_pasta));
                list.add(new FoodItem("pas2", "Red Sauce Pasta", "Pasta", "Tangy tomato basil sauce with Italian herbs and olives", 159.0, 4.6, R.drawable.img_pasta));
                list.add(new FoodItem("pas3", "Baked Mac & Cheese", "Pasta", "Macaroni baked with a thick, gooey golden cheese crust", 199.0, 4.9, R.drawable.img_pasta));
                break;
            case "Chinese":
                list.add(new FoodItem("c1", "Veg Manchurian", "Chinese", "Crispy veggie balls tossed in savory garlic soy sauce", 149.0, 4.7, R.drawable.img_chinese));
                list.add(new FoodItem("c2", "Hakka Noodles", "Chinese", "Stir-fried noodles with crisp vegetables and oriental spices", 149.0, 4.6, R.drawable.img_chinese));
                list.add(new FoodItem("c3", "Veg Fried Rice", "Chinese", "Wok-tossed rice with fresh garden vegetables", 169.0, 4.8, R.drawable.img_chinese));
                break;
            case "South Indian":
                list.add(new FoodItem("si1", "Masala Dosa", "South Indian", "Crispy fermented crepe stuffed with spiced potato masala, served with chutneys & sambhar", 119.0, 4.8, R.drawable.img_dosa));
                list.add(new FoodItem("si2", "Plain Dosa", "South Indian", "Thin, golden, and crispy golden crepe served with coconut chutney & sambhar", 90.0, 4.6, R.drawable.img_dosa));
                list.add(new FoodItem("si3", "Mysore Masala Dosa", "South Indian", "Crispy dosa spread with spicy red garlic chutney and potato stuffing", 140.0, 4.9, R.drawable.img_dosa));
                list.add(new FoodItem("si4", "Rava Dosa", "South Indian", "Crispy, lacy semolina crepe spiced with cumin, ginger, and green chilies", 130.0, 4.7, R.drawable.img_dosa));
                list.add(new FoodItem("si5", "Idli Sambhar", "South Indian", "Steamed fluffy rice cakes served with hot lentil soup and coconut chutney", 80.0, 4.8, R.drawable.img_idli));
                list.add(new FoodItem("si6", "Medu Vada", "South Indian", "Crispy, golden-fried savory lentil doughnuts served with sambhar", 70.0, 4.7, R.drawable.img_vada));
                list.add(new FoodItem("si7", "Uttapam", "South Indian", "Thick savory pancake topped with finely chopped onions and tomatoes", 110.0, 4.6, R.drawable.img_dosa));
                list.add(new FoodItem("si8", "Onion Uttapam", "South Indian", "Fluffy thick pancake loaded with caramelized onions and fresh coriander", 130.0, 4.8, R.drawable.img_dosa));
                list.add(new FoodItem("si9", "Pongal", "South Indian", "Comforting and creamy South Indian rice and lentil dish tempered with pepper and ghee", 100.0, 4.5, R.drawable.img_idli));
                list.add(new FoodItem("si10", "Mini Idli", "South Indian", "Bite-sized steamed idlis dunked in hot sambhar and ghee", 90.0, 4.7, R.drawable.img_idli));
                break;
            case "Snacks & Nashta":
                list.add(new FoodItem("sn1", "Aloo Puri", "Snacks & Nashta", "Spicy potato curry served with fluffy fried puris", 110.0, 4.8, R.drawable.img_thali));
                list.add(new FoodItem("sn2", "Khaman", "Snacks & Nashta", "Soft, spongy, and savory steamed gram flour snack", 70.0, 4.7, R.drawable.img_dhokla));
                list.add(new FoodItem("sn3", "Nylon Khaman", "Snacks & Nashta", "Super soft, melt-in-the-mouth textured steamed Khaman", 80.0, 4.8, R.drawable.img_dhokla));
                list.add(new FoodItem("sn4", "Khandvi", "Snacks & Nashta", "Rolled yellow gram flour sheets tempered with mustard", 90.0, 4.7, R.drawable.img_dhokla));
                list.add(new FoodItem("sn5", "Patra", "Snacks & Nashta", "Colocasia leaves rolled with spiced gram flour and steamed", 80.0, 4.6, R.drawable.img_dhokla));
                list.add(new FoodItem("sn6", "Fafda", "Snacks & Nashta", "Crispy, crunchy fried gram flour snack served with papaya sambharo", 90.0, 4.8, R.drawable.img_samosa));
                list.add(new FoodItem("sn7", "Jalebi", "Snacks & Nashta", "Crispy, deep-fried wheat flour spirals soaked in saffron sugar syrup", 70.0, 4.9, R.drawable.img_dessert));
                list.add(new FoodItem("sn8", "Gujarati Sev Khamani", "Snacks & Nashta", "Crushed chana dal tempered with spices and topped with crunchy sev", 90.0, 4.8, R.drawable.img_dhokla));
                list.add(new FoodItem("sn9", "Methi Gota", "Snacks & Nashta", "Deep-fried savory fenugreek and gram flour dumplings", 60.0, 4.6, R.drawable.img_samosa));
                list.add(new FoodItem("sn10", "Handvo", "Snacks & Nashta", "Traditional Gujarati savory baked vegetable cake", 100.0, 4.7, R.drawable.ic_snacks_default));
                list.add(new FoodItem("sn11", "Samosa", "Snacks & Nashta", "Crispy pastry filled with spiced potatoes and peas", 30.0, 4.9, R.drawable.img_samosa));
                list.add(new FoodItem("sn12", "Kachori", "Snacks & Nashta", "Deep-fried round pastry stuffed with spiced lentil filling", 35.0, 4.8, R.drawable.img_samosa));
                list.add(new FoodItem("sn13", "Dabeli", "Snacks & Nashta", "Spicy mashed potato filling stuffed in pav with chutneys and sev", 50.0, 4.8, R.drawable.img_vada_pav));
                list.add(new FoodItem("sn14", "Vada Pav", "Snacks & Nashta", "Spiced potato fritter tucked inside a soft bread bun with chutneys", 40.0, 4.9, R.drawable.img_vada_pav));
                list.add(new FoodItem("sn15", "Poha", "Snacks & Nashta", "Flattened rice tempered with mustard, green chilies, and turmeric", 50.0, 4.7, R.drawable.img_dhokla));
                list.add(new FoodItem("sn16", "Aloo Tikki", "Snacks & Nashta", "Crispy spiced potato patties served with chutneys", 60.0, 4.7, R.drawable.img_burger));
                list.add(new FoodItem("sn17", "Bread Pakora", "Snacks & Nashta", "Bread slices stuffed with spiced potatoes, dipped in batter and fried", 45.0, 4.6, R.drawable.img_samosa));
                list.add(new FoodItem("sn18", "Pav Bhaji", "Snacks & Nashta", "Thick spiced vegetable curry served with soft buttered bread rolls", 140.0, 4.9, R.drawable.img_pav_bhaji));
                break;
            case "Gujarati Food":
                list.add(new FoodItem("g1", "Gujarati Thali", "Gujarati Food", "Traditional pure veg feast with dal, shaak, puris, rotli, and sweets", 179.0, 4.9, R.drawable.img_thali));
                list.add(new FoodItem("g2", "Dhokla", "Gujarati Food", "Soft, spongy, and tempered savory steamed gram flour cakes", 99.0, 4.7, R.drawable.img_dhokla));
                list.add(new FoodItem("g3", "Khandvi", "Gujarati Food", "Delicate rolled gram flour sheets tempered with mustard and coconut", 129.0, 4.8, R.drawable.img_dhokla));
                break;
            case "Punjabi Food":
                list.add(new FoodItem("pun1", "Paneer Butter Masala", "Punjabi Food", "Rich velvety tomato gravy with soft paneer cubes and butter", 229.0, 4.9, R.drawable.img_paneer));
                list.add(new FoodItem("pun2", "Dal Makhani", "Punjabi Food", "Slow-cooked black lentils in creamy butter and cream sauce", 189.0, 4.8, R.drawable.img_dal));
                list.add(new FoodItem("pun3", "Chole Bhature", "Punjabi Food", "Spicy chickpea curry served with fluffy fried bread", 149.0, 4.9, R.drawable.img_dal));
                break;
            case "Desserts":
                list.add(new FoodItem("d1", "Chocolate Brownie", "Desserts", "Rich, fudgy chocolate brownie baked to perfection", 119.0, 4.9, R.drawable.img_dessert));
                list.add(new FoodItem("d2", "Gulab Jamun", "Desserts", "Deep-fried milk solid dumplings soaked in rose-scented syrup", 79.0, 4.8, R.drawable.img_dessert));
                list.add(new FoodItem("d3", "Ice Cream", "Desserts", "Creamy vanilla or chocolate scoops", 59.0, 4.7, R.drawable.img_dessert));
                break;
            case "Beverages":
                list.add(new FoodItem("bev1", "Cold Coffee", "Beverages", "Blended creamy iced coffee topped with froth", 89.0, 4.7, R.drawable.img_beverage));
                list.add(new FoodItem("bev2", "Mango Shake", "Beverages", "Thick and refreshing fresh mango pulp blended with milk", 99.0, 4.8, R.drawable.img_beverage));
                list.add(new FoodItem("bev3", "Chocolate Milkshake", "Beverages", "Rich chocolate syrup blended with cold milk and ice cream", 99.0, 4.9, R.drawable.img_beverage));
                break;
            default:
                break;
        }
        return list;
    }
}
