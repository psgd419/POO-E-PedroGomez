public class Triangulo {

    //atributos
    public int id;
    public int nlados;
    public int nvertices;
    public String color;
    public double area;
    public double perimetro;
    public String tipo;
    public double base;
    public double altura;
    public double lado1;
    public double lado2;
    public double lado3;

    //metodos
    public void calcularArea(){
        //código para calcular el área del triángulo
        area = base * altura;
    }
    public void calcularPerimetro(){
        //código para calcular el perimetro del triángulo
        perimetro = lado1 + lado2 + lado3;
    }
    public double calcularAngulos(){
        //código para calcular los ángulos
        double angulo1 = Math.acos((Math.pow(lado2, b:2) + Math.pow(lado3, b:2))
        return angulo1 + angulo2 + angulo3;
    }
}