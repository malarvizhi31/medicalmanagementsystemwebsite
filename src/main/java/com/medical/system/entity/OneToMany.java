package com.medical.system.entity;

public @interface OneToMany {

    String mappedBy();

    String cascade();

    String fetch();

}
