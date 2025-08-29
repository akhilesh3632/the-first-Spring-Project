package com.maskara.Ep1Spring;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class StrawberryFrosting implements Syrup{
    @Override
    public String getSyrupType() {
        return "Strawberry frosting";
    }
}
