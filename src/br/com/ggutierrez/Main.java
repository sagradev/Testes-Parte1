package br.com.ggutierrez;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<String> pessoas = new ArrayList<>();

    System.out.println("Digite os nomes das pessoas seguindo o formato 'Nome,Sexo' utilizando para sexo M ou F (ou 'sair' para finalizar)");

    while(true){
        String entrada = sc.nextLine();

        if(entrada.equalsIgnoreCase("Sair")){
            break;
        }
        String[] partes = entrada.split(",");
        if (partes.length != 2){
            System.out.println("Entrada inválida. Por favor, siga o formato 'Nome,Sexo'.");
            continue;

        }
        pessoas.add(partes[0].trim() + "," + partes[1].trim());
    }


    List<String> mulheres = pessoas.stream()
            .filter(p -> p.split(",")[1].equalsIgnoreCase("F"))
            .map(p-> p.split(",")[0].trim())
            .toList();

    System.out.println("\n **** Mulheres ****");
    mulheres.forEach(System.out::println);

    sc.close();

    }
}
