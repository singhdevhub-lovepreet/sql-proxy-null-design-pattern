package sql.shape;

import sql.attributes.Color;
import sql.attributes.Material;

public class Circle implements Shape{

    private Color color; // has-a
    private Material material; // has-a

    @Override
    public String getName() {
        return "circle";
    }

    public Circle(Color color, Material material){
        this.color = color;
        this.material = material;
        System.out.println(getName() + " " + color.getColor());
    }

    public Circle(Color color){
        this.color = color;
    }

    public Circle(){

    }

}
