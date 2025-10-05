package pokeDexSanti;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Scanner;

public class TestOkHttp {
    public static void main(String[] args) {
        OkHttpClient client = new OkHttpClient();
        ObjectMapper objectMapper = new ObjectMapper();
        Scanner scanner = new Scanner(System.in);

      
        System.out.print("Ingresa el nombre de un Pokémon: ");
        String pokemonName = scanner.nextLine().toLowerCase();

        String url = "https://pokeapi.co/api/v2/pokemon/" + pokemonName;
        Request request = new Request.Builder().url(url).build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                System.out.println("Error en la petición: " + response.code());
                return;
            }

            // Parsear la respuesta JSON
            JsonNode jsonNode = objectMapper.readTree(response.body().string());

            // Extraer información relevante
            int id = jsonNode.get("id").asInt();
            String name = jsonNode.get("name").asText();
            double height = jsonNode.get("height").asDouble() / 10; //  metros
            double weight = jsonNode.get("weight").asDouble() / 10; //  kg
            String type = jsonNode.get("types").get(0).get("type").get("name").asText();
            String spriteUrl = jsonNode.get("sprites").get("front_default").asText(); 

            
            System.out.println("\nInformación del Pokémon: ");
            System.out.println("Número de PokéDex: " + id);
            System.out.println("Nombre: " + name.toUpperCase());
            System.out.println("Altura: " + height + " m");
            System.out.println("Peso: " + weight + " kg");
            System.out.println("Tipo: " + type);
            

        } catch (IOException e) {
            System.out.println("Error: (No se ha encontrado tu pokemon)" + e.getMessage());
        }

        scanner.close();
    }
}
