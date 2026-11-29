package com.example.oop_48_eco_resort_such_as_dusai.owner;

import java.io.Serializable;

public class FinanceItem implements Serializable {
    private String name, amount;

    public FinanceItem(String name, String amount) {
        this.name = name;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }
}
