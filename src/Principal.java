import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws Exception {
         Scanner leitura = new Scanner(System.in);
        System.out.println("Digite o livro para buscar informações: ");
        var busca = leitura.nextLine();
        String endereco = "https://www.googleapis.com/books/v1/volumes?q=" + busca + "&apikey=AIzaSyAmY9J0V4GAVUFSJ06XVPlxh9QlRxk6Gvo";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(endereco))
            .build(); 
        HttpResponse<String> response = client
            .send(request, BodyHandlers.ofString());

        System.out.println(response.body());
    }
}
