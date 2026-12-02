package ud2;
public class MultiploDeN {
public static void main(String[] args) {
    
int num = 7;

int multiplo = 7;

int resto = num % multiplo;
int falta = multiplo - resto;

System.out.println("Para el siguiente multiplo de " + multiplo +" falta sumar: "+ falta);


String esMultiplo = resto == 0 ? "Es multiplo de "+ multiplo : " faltan " + falta + " para ser multiplo";

System.out.println(esMultiplo);


}
}
