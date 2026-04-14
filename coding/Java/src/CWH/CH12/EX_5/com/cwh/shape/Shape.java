package CH12.EX_5.com.cwh.shape ;
class Shape1{
    int dim1,dim2;
    Shape1(int dim1,int dim2){
        this.dim1=dim1;
        this.dim2=dim2;
    }
    public int getDim1() {
        return dim1;
    }

    public void setDim1(int dim1) {
        this.dim1 = dim1;
    }

    public int getDim2() {
        return dim2;
    }

    public void setDim2(int dim2) {
        this.dim2 = dim2;
    }
}
class Rectangle extends Shape1{
    Rectangle(int dim1,int dim2){
        super(dim1,dim2);
    }
    public int area(){
        return this.dim1*this.dim2;
    }
}
class Square  extends Shape1{
    Square(int dim1){
        super(dim1,-1);
    }
    public int area(){
        return this.dim1*this.dim1;
    }
}
class Circle  extends Shape1{
    Circle(int dim1){
        super(dim1,-1);
    }
    public double area(){
        return Math.PI*this.dim1*this.dim1;
    }
}
class Cylinder  extends Shape1{
    Cylinder(int dim1,int dim2){
        super(dim1,dim2);
    }
    public double area(){
        return (2*Math.PI*this.dim1*this.dim2)+(2*Math.PI*this.dim1*this.dim1);
    }
}
class Sphere  extends Shape1{
    Sphere(int dim1){
        super(dim1,-1);
    }
    public double area(){
        return 4*Math.PI*this.dim1*this.dim1;
    }
}
public class Shape{
    public static void main(String[] args) {

    }
}

