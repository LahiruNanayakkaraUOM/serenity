package com.plants.qa.api.dto;

import java.util.Objects;

/**
 * Request DTO for creating/updating a plant.
 */
public class PlantRequest {

    private int id;
    private String name;
    private double price;
    private Integer quantity;
    private CategoryRef category;

    public PlantRequest() {}

    public PlantRequest(int id, String name, double price, Integer quantity, CategoryRef category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
    }

    public static PlantRequest create(String name, double price, int quantity, int categoryId) {
        PlantRequest r = new PlantRequest();
        r.setId(0);
        r.setName(name);
        r.setPrice(price);
        r.setQuantity(quantity);
        r.setCategory(new CategoryRef(categoryId));
        return r;
    }

    public static PlantRequest withoutQuantity(String name, double price, int categoryId) {
        PlantRequest r = new PlantRequest();
        r.setId(0);
        r.setName(name);
        r.setPrice(price);
        r.setCategory(new CategoryRef(categoryId));
        return r;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public CategoryRef getCategory() { return category; }
    public void setCategory(CategoryRef category) { this.category = category; }

    public static class CategoryRef {
        private int id;
        private String name;
        private String parent;
        private Object subCategories;

        public CategoryRef() {}
        public CategoryRef(int id) { this.id = id; }
        public CategoryRef(int id, String name, String parent) {
            this.id = id;
            this.name = name;
            this.parent = parent;
            this.subCategories = new Object[0];
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getParent() { return parent; }
        public void setParent(String parent) { this.parent = parent; }
        public Object getSubCategories() { return subCategories; }
        public void setSubCategories(Object subCategories) { this.subCategories = subCategories; }
    }
}
