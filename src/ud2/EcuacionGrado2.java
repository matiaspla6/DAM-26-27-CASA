package ud2;
public class EcuacionGrado2 {
public static void main(String[] args) {
    
double a = 10.;

double b = 33.;
double c = 2.;

double x1 = (- b + Math.sqrt(Math.pow(b, 2) - 4 * a * c)) / (2 * a);



String resultado = Math.pow(b, 2) - 4 * a * c >= 0 ? "El resultado es "+x1 : "Discriminante menor que 0";

System.out.println(resultado);
}

}
