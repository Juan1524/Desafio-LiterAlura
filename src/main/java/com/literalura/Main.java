package com.literalura;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ApiService api = new ApiService();
        DatabaseService db = new DatabaseService();
        db.init();

        int option;
        do {
            System.out.println("\n===== LiterAlura =====");
            System.out.println("1. Buscar libro por título y guardar");
            System.out.println("2. Listar todos los libros guardados");
            System.out.println("3. Listar autores");
            System.out.println("4. Buscar libros por idioma");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("Ingrese título: ");
                    String title = sc.nextLine();
                    Book book = api.searchBook(title);
                    if (book != null) {
                        db.saveBook(book);
                        System.out.println("Guardado: " + book);
                    } else {
                        System.out.println("No encontrado.");
                    }
                }
                case 2 -> db.listBooks();
                case 3 -> db.listAuthors();
                case 4 -> {
                    System.out.print("Ingrese idioma (ej: en, es): ");
                    String lang = sc.nextLine();
                    db.listBooksByLanguage(lang);
                }
                case 5 -> System.out.println("Adiós!");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 5);
    }
}
