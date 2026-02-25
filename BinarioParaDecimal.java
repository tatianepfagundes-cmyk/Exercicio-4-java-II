import java.util.Scanner; 
 
public class BinarioParaDecimal { 
 
    public static void main(String[] args) { 
 
        Scanner scanner = new Scanner(System.in); 
 
        System.out.print("Digite um número em binário: "); 
        String binario = scanner.nextLine(); 
 
        int decimal = Integer.parseInt(binario, 2); 
 
        System.out.println("Valor em decimal: " + decimal); 
 
        scanner.close(); 
    } 
}