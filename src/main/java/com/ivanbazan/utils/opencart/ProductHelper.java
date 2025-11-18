package com.ivanbazan.utils.opencart;

import java.util.HashMap;
import java.util.Map;

public class ProductHelper {

    // Map linking product description to product_id
    private static final Map<String, String> PRODUCT_IDS = new HashMap<>();

    static {
        PRODUCT_IDS.put("Samsung Galaxy Tab 10.1", "49");
        PRODUCT_IDS.put("Canon EOS 5D", "30");
        PRODUCT_IDS.put("MacBook Air", "44");
        PRODUCT_IDS.put("Nikon D300", "31");
    }

    /**
     * Returns the product_id for a given product description.
     *
     * @param productDescription the visible name of the product (e.g. "Canon EOS
     *                           5D")
     * @return the corresponding product_id (e.g. "30"), or null if not found
     */
    public static String getProductId(String productDescription) {
        return PRODUCT_IDS.get(productDescription);
    }
}
