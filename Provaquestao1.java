import java.util.Scanner;

public class Provaquestao1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite as 8 notas anuais:");
        System.out.print("Nota 1: ");
        double n1 = scanner.nextDouble();
        System.out.print("Nota 2: ");
        double n2 = scanner.nextDouble();
        System.out.print("Nota 3: ");
        double n3 = scanner.nextDouble();
        System.out.print("Nota 4: ");
        double n4 = scanner.nextDouble();
        System.out.print("Nota 5: ");
        double n5 = scanner.nextDouble();
        System.out.print("Nota 6: ");
        double n6 = scanner.nextDouble();
        System.out.print("Nota 7: ");
        double n7 = scanner.nextDouble();
        System.out.print("Nota 8: ");
        double n8 = scanner.nextDouble();
        
        // Médias bimestrais (2 notas cada)
        double mediaBim1 = (n1 + n2) / 2;
        double mediaBim2 = (n3 + n4) / 2;
        double mediaBim3 = (n5 + n6) / 2;
        double mediaBim4 = (n7 + n8) / 2;
        
        // Médias semestrais (2 médias bimestrais cada)
        double mediaSem1 = (mediaBim1 + mediaBim2) / 2;
        double mediaSem2 = (mediaBim3 + mediaBim4) / 2;
        
        // Média final anual
        double mediaFinal = (mediaSem1 + mediaSem2) / 2;
        
        // Apresentação dos resultados
        System.out.println("\n--- Resultados ---");
        System.out.printf("Média do 1º bimestre: %.2f\n", mediaBim1);
        System.out.printf("Média do 2º bimestre: %.2f\n", mediaBim2);
        System.out.printf("Média do 3º bimestre: %.2f\n", mediaBim3);
        System.out.printf("Média do 4º bimestre: %.2f\n", mediaBim4);
        
        System.out.printf("Média do 1º semestre: %.2f\n", mediaSem1);
        System.out.printf("Média do 2º semestre: %.2f\n", mediaSem2);
        
        System.out.printf("Média final anual: %.2f\n", mediaFinal);
        
        scanner.close();
    }
}
