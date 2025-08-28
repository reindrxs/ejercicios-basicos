public class Ejercicio2 {
    public static void main(String[] args) {
        //Determinar si el número es par o impar

        int num = 17;

        if(num % 2 == 0){
            System.out.println("El número es par");
        } else{
            System.out.println("El número es impar");
        }

        //Operador Ternario
        String resultado = num % 2 == 0 ? "El número es par" : "El número es impar";
        System.out.println(resultado);
    }
}
