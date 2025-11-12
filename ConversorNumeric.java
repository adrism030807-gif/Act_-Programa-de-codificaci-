package PEO;
import java.util.Scanner;

public class ConversorNumeric {
    
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        boolean volemContinuar = true;
        
        // Bucle principal del programa
        while (volemContinuar) {
            System.out.println("\n=== CONVERSOR DE SISTEMES DE NUMERACIO ===");
            System.out.println("Prefixos disponibles:");
            System.out.println(" - Decimal: sense prefix (ex: 25)");
            System.out.println(" - Binari: 0b (ex: 0b1011)");
            System.out.println(" - Hexadecimal: 0x (ex: 0x1F)");
            System.out.print("\nIntrodueix un numero: ");
            
            String entradaUsuari = teclat.nextLine().trim();
            
            // Detectem la base segons el prefix
            String base = detectarBase(entradaUsuari);
            int numeroDecimal = 0;
            boolean entradaValida = true;

            try {
                // Segons la base fem la conversió a decimal
                switch (base) {
                    case "decimal":
                        numeroDecimal = Integer.parseInt(entradaUsuari);
                        break;
                    case "binari":
                        numeroDecimal = binariADecimal(entradaUsuari.substring(2));
                        break;
                    case "hexadecimal":
                        numeroDecimal = hexadecimalADecimal(entradaUsuari.substring(2));
                        break;
                    default:
                        entradaValida = false;
                        break;
                }
            } catch (Exception e) {
                entradaValida = false;
            }

            // Comprovem si hi ha hagut algun error
            if (!entradaValida) {
                System.out.println("Error: El número introduït no és vàlid.");
                continue;
            }

            // No acceptem negatius
            if (numeroDecimal < 0) {
                System.out.println("Error: Introdueix un número positiu.");
                continue;
            }
            
            // Fem les conversions i mostrem tot
            mostrarConversions(numeroDecimal);
            
            // Preguntem si vol fer més conversions
            System.out.print("\nVols convertir un altre número? (s/n): ");
            String respostaUsuari = teclat.nextLine();
            
            if (!respostaUsuari.equals("s")) {
                volemContinuar = false;
                System.out.println("Fins aviat!");
            }
        }
        
        teclat.close();
    }

    // Detecta la base segons el prefix
    public static String detectarBase(String numero) {
        if (numero.startsWith("0b")) {
            return "binari";
        } else if (numero.startsWith("0x")) {
            return "hexadecimal";
        } else {
            return "decimal";
        }
    }

    // Calcula base elevat a exponent sense usar Math.pow
    public static int calcularPotencia(int base, int exponent) {
        int valorFinal = 1;
        for (int i = 0; i < exponent; i++) {
            valorFinal = valorFinal * base;
        }
        return valorFinal;
    }

    // Passa de binari a decimal manualment
    public static int binariADecimal(String numeroBinari) {
        int resultatFinal = 0;
        int longitud = numeroBinari.length();
        for (int i = 0; i < longitud; i++) {
            char digit = numeroBinari.charAt(longitud - 1 - i);
            if (digit != '0' && digit != '1') {
                throw new NumberFormatException();
            }
            if (digit == '1') {
                resultatFinal += calcularPotencia(2, i);
            }
        }
        return resultatFinal;
    }

    // Passa d'hexadecimal a decimal manualment
    public static int hexadecimalADecimal(String numeroHexadecimal) {
        int resultatFinal = 0;
        int longitud = numeroHexadecimal.length();
        numeroHexadecimal = numeroHexadecimal.toUpperCase();

        for (int i = 0; i < longitud; i++) {
            char digit = numeroHexadecimal.charAt(longitud - 1 - i);
            int valorDigit;
            
            if (digit >= '0' && digit <= '9') {
                valorDigit = digit - '0';
            } else if (digit >= 'A' && digit <= 'F') {
                valorDigit = 10 + (digit - 'A');
            } else {
                throw new NumberFormatException();
            }

            resultatFinal += valorDigit * calcularPotencia(16, i);
        }

        return resultatFinal;
    }

    // Passa de decimal a binari dividint per 2
    public static String decimalABinari(int numeroDecimal) {
        // Cas especial del zero
        if (numeroDecimal == 0) {
            return "0b0";
        }
        
        String resultBinari = "";
        int numeroDividir = numeroDecimal;
        
        // Anem dividint entre 2 i agafant els residus
        while (numeroDividir > 0) {
            int restaDivisio = numeroDividir % 2;
            resultBinari = restaDivisio + resultBinari;
            numeroDividir = numeroDividir / 2;
        }
        
        return "0b" + resultBinari;
    }
    
    // Passa de decimal a hexadecimal dividint per 16
    public static String decimalAHexadecimal(int numeroDecimal) {
        // Cas especial del zero
        if (numeroDecimal == 0) {
            return "0x0";
        }
        
        String resultHexadecimal = "";
        int numeroDividir = numeroDecimal;
        
        // Anem dividint entre 16 i convertint els residus
        while (numeroDividir > 0) {
            int restaDivisio = numeroDividir % 16;
            
            // Convertim el número a la lletra corresponent
            String digitHexa = "";
            switch (restaDivisio) {
                case 0: digitHexa = "0"; break;
                case 1: digitHexa = "1"; break;
                case 2: digitHexa = "2"; break;
                case 3: digitHexa = "3"; break;
                case 4: digitHexa = "4"; break;
                case 5: digitHexa = "5"; break;
                case 6: digitHexa = "6"; break;
                case 7: digitHexa = "7"; break;
                case 8: digitHexa = "8"; break;
                case 9: digitHexa = "9"; break;
                case 10: digitHexa = "A"; break;
                case 11: digitHexa = "B"; break;
                case 12: digitHexa = "C"; break;
                case 13: digitHexa = "D"; break;
                case 14: digitHexa = "E"; break;
                case 15: digitHexa = "F"; break;
            }
            
            resultHexadecimal = digitHexa + resultHexadecimal;
            numeroDividir = numeroDividir / 16;
        }
        
        return "0x" + resultHexadecimal;
    }
    
    // Mostra el numero en els tres formats
    public static void mostrarConversions(int numeroDecimal) {
        System.out.println("\n--- RESULTATS DE LA CONVERSIO ---");
        System.out.println("Decimal: " + numeroDecimal);
        System.out.println("Binari: " + decimalABinari(numeroDecimal));
        System.out.println("Hexadecimal: " + decimalAHexadecimal(numeroDecimal));
    }
}
