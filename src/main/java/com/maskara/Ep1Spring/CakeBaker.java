package com.maskara.Ep1Spring;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
        System.out.println("Baking cake with "+frosting.getFrostingType()+"and"+syrup.getSyrupType()+"....");
        System.out.println("Mixing batter...");
        System.out.println("Baking...");
        System.out.println("Applying " );
        System.out.println("Drizzling " );
        System.out.println("Cake is ready! 🎂"); System.out.println("Mixing batter...");

    }
}
