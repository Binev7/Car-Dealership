package com.company.oop.dealership.models;

import com.company.oop.dealership.models.contracts.Vehicle;
import com.company.oop.dealership.models.contracts.Comment;
import com.company.oop.dealership.models.contracts.Commentable;
import com.company.oop.dealership.models.enums.VehicleType;
import com.company.oop.dealership.utils.ValidationHelpers;

import java.util.ArrayList;
import java.util.List;

import static java.lang.String.format;

public abstract class VehicleImpl implements Vehicle, Commentable {

    private static final int MAKE_NAME_LEN_MIN = 2;
    private static final int MAKE_NAME_LEN_MAX = 15;
    private static final int MODEL_NAME_LEN_MIN = 1;
    private static final int MODEL_NAME_LEN_MAX = 15;
    private static final double PRICE_VAL_MIN = 0;
    private static final double PRICE_VAL_MAX = 1000000;

    private static final String MAKE_NAME_LEN_ERR = format(
            "Make must be between %s and %s characters long!",
            MAKE_NAME_LEN_MIN,
            MAKE_NAME_LEN_MAX);

    private static final String MODEL_NAME_LEN_ERR = format(
            "Model must be between %s and %s characters long!",
            MODEL_NAME_LEN_MIN,
            MODEL_NAME_LEN_MAX);

    private static final String PRICE_VAL_ERR = format(
            "Price must be between %.1f and %.1f!",
            PRICE_VAL_MIN,
            PRICE_VAL_MAX);

    private String make;
    private String model;
    private double price;
    private final List<Comment> comments;

    public VehicleImpl(String make, String model, double price) {
        setMake(make);
        setModel(model);
        setPrice(price);
        this.comments = new ArrayList<>();
    }

    @Override
    public String getMake() {
        return make;
    }

    protected void setMake(String make) {
        ValidationHelpers.validatePattern(
                make,
                String.format(".{%d,%d}", MAKE_NAME_LEN_MIN, MAKE_NAME_LEN_MAX), MAKE_NAME_LEN_ERR);
        this.make = make;
    }

    @Override
    public String getModel() {
        return model;
    }

    protected void setModel(String model) {
        ValidationHelpers.validatePattern(
                model,
                String.format(".{%d,%d}", MODEL_NAME_LEN_MIN, MODEL_NAME_LEN_MAX), MODEL_NAME_LEN_ERR);
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    protected void setPrice(double price) {
        ValidationHelpers.validateDecimalRange(
                price,
                PRICE_VAL_MIN,
                PRICE_VAL_MAX,
                PRICE_VAL_ERR);
        this.price = price;
    }

    @Override
    public abstract int getWheels();

    @Override
    public abstract VehicleType getType();

    @Override
    public List<Comment> getComments() {
        return new ArrayList<>(comments);
    }
    @Override
    public void addComment(Comment comment) {
        this.comments.add(comment);
    }
    @Override
    public void removeComment(Comment comment) {
        this.comments.remove(comment);
    }
}
