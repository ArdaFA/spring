package com.ardazakli.bean;

import lombok.Getter;
import lombok.Setter;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Named;

@Named(value = "cdiBean")
@ApplicationScoped
@Getter
@Setter
public class JsfBean {

    private String message;

    public JsfBean() {
        this.message = "su siktigimin egitime sonunda basladik galiba bu mesaj calisiyo mk ";
    }
}
