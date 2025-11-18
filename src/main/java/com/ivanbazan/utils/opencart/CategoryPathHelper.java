package com.ivanbazan.utils.opencart;

import java.util.HashMap;
import java.util.Map;

public class CategoryPathHelper {

    // Map that links category descriptions to their URL path values
    private static final Map<String, String> CATEGORY_PATHS = new HashMap<>();

    static {
        CATEGORY_PATHS.put("Tablets", "57");
        CATEGORY_PATHS.put("Cameras", "33");
        CATEGORY_PATHS.put("Laptops & Notebooks", "18");
    }

    /**
     * Returns the path associated with a given product category description.
     *
     * @param categoryDescription the name of the category (e.g. "Cameras")
     * @return the corresponding path (e.g. "33"), or null if not found
     */
    public static String getPath(String categoryDescription) {
        return CATEGORY_PATHS.get(categoryDescription);
    }
}
