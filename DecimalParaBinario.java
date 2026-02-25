public class DecimalParaBinario { 
 
    public static void main(String[] args) { 
 
        for (int numero = 0; numero <= 100; numero++) { 
 
            String binario = Integer.toBinaryString(numero); 
 
            System.out.println(numero + " = " + binario); 
        } 
    } 
} 