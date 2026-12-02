package ud2;

public class CosteViaje {
public static void main(String[] args) {
    

System.out.println(costeViaje(100, (byte) 3, 6));


}

static double costeViaje (double km, byte tipoCombustible, double consumoMedio){

final double GASOLINA = 1.521;
final double DIESEL = 1.435;
final double ELECCTRICIDAD = 0.16591;
double consumo = 0;
if(tipoCombustible == 1){
consumo = (km * consumoMedio) / 100 * GASOLINA;

}else if(tipoCombustible == 2){
    consumo = (km * consumoMedio) / 100 * DIESEL;
}else if(tipoCombustible == 3){
    consumo = (km * consumoMedio) / 100 * ELECCTRICIDAD;
}


return consumo;

}


}
