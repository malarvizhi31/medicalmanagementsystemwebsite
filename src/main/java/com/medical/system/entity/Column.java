package com.medical.system.entity;

public @interface Column {

    boolean nullable();

    int length();

    boolean unique();

}
