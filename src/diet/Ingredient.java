package diet;

import java.util.Optional;

public class Ingredient {
    private NutritionalElement name;
    private double quantity;
    public Ingredient(String name, double quantity,Food f){
        Optional<NutritionalElement> r = f.rawMaterials().stream().filter(d->d.getName().equals(name)).findFirst();
        if(r.isPresent()) this.name = r.get();
        Optional<NutritionalElement> p = f.products().stream().filter(d->d.getName().equals(name)).findFirst();
        if(p.isPresent()) this.name = p.get();
        this.quantity = quantity;
    }

    public NutritionalElement getName(){
        return name;
    }

    public double getQuantity(){
        return quantity;
    }
}
