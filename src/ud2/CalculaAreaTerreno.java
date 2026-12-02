package ud2;
public class CalculaAreaTerreno {
public static void main(String[] args) {
    

double a = 10;
double b = 15;
double c  = 8;



double areaRectangulo = b * c; 
double alturaTriangulo = a -c;
double areaTriangulo = b * alturaTriangulo / 2.;

double areaTotal = areaRectangulo + areaTriangulo;

double ladoInclinado = Math.sqrt(Math.pow(b, 2)+ (Math.pow(alturaTriangulo, 2)));
double perimetro = a + b + c + ladoInclinado;
System.out.println("Perimetro es: " + perimetro);
System.out.println("Area total es de: "+ areaTotal);


}
}
