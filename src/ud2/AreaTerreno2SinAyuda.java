package ud2;
public class AreaTerreno2SinAyuda {
public static void main(String[] args) {
    

// Area de arriba

double radio = 12.;

double areaArriba = Math.PI * Math.pow(radio, 2) / 2.;


// Altura triangulo teniendo H y R
double hipotenusa = 10;
double alturaTriangulo = Math.sqrt((Math.pow(hipotenusa, 2) - Math.pow(radio, 2)));

double areaAbajo = radio * alturaTriangulo; 

double areaTotal = areaAbajo + areaArriba;

//Perimetro arriba

double perimetroArriba = 2 * Math.PI * radio / 2.;


System.out.println(perimetroArriba);


// Perimetro abajo

double perimetroAbajo = hipotenusa * 2.;

double perimetro = perimetroAbajo * perimetroArriba;

System.out.println(perimetro);
System.out.println(areaTotal);

}
}
