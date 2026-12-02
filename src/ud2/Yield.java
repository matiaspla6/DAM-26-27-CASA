package ud2;

public class Yield {
public static void main(String[] args) {
    

int nu = 3;



String nom = switch (nu) {
    case 1 ->{
        System.out.println("Se ha cambiado el nomnbre");
        yield "Jesus";
    }
        
    case 2 ->{
        System.out.println("Cambio de nombnre");
        yield "Antonio";
    }
        case 4 -> {
            System.out.println("Cambio de nombre");
            yield "Matias";
        }

        default ->{
            System.out.println("No se cambio");
            yield " ";
        }


    
};
System.out.println(nom);
}}
