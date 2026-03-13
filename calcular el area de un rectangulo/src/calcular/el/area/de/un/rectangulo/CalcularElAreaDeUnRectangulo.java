package calcular.el.area.de.un.rectangulo;

public class CalcularElAreaDeUnRectangulo {

    // Metodo que recibe dos parametros y retorna un resultado
    public static double calcularArea(double base, double altura){
        double area = base * altura;
        return area;
    } 
 
    
    public static void main(String[] args) {
        double base =5;
        double altura =4;
        
    // Llamada al método
    double resultado = calcularArea(base, altura);
    
    // Mostrar resultado en consola
    System.out.println("El área del rectangulo es " + resultado);
    }
}
