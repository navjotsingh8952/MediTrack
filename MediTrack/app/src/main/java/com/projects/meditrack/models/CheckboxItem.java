package com.projects.meditrack.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@AllArgsConstructor
@Getter
@Setter
public class CheckboxItem {
    private String name;
    private int id;
    private boolean checked;
    private int count;

    public void incrementCount() {
        this.count++;
    }

    public void decrementCount() {
        if (this.count > 0) this.count--;
    }
}

