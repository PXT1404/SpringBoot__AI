package com.iot.collection_generics;

import java.util.*;

public class CategoryService {
    private
    final Set<String> categories = new HashSet<>();

    public void add(List<String> categoryList){
        for(String s: categoryList)
            categories.add(s);
    }
    public Set<String> getAllCategories() {
        return new HashSet<>(categories);
    }

    public boolean exists(String categoryName) {
        if (categoryName == null) return false;
        return categories.contains(categoryName);
    }

    public int size(){
        return categories.size();
    }
    public List<String> convertToList(){
        return new ArrayList<>(categories);
    }
    public Set<String> getSortedCategories(){
        return new TreeSet<>(categories);
    }
}
