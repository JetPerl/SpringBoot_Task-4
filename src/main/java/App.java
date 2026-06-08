import model.User;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.List;

public class App {
    private static final String URL = "http://94.198.50.185:7081/api/users";
    private static final RestTemplate restTemplate = new RestTemplate();
    private static String sessionId;

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        ResponseEntity<String> responseGet = restTemplate.getForEntity(URL, String.class);

        List<String> cookies = responseGet.getHeaders().get("Set-Cookie");
        if (cookies != null && !cookies.isEmpty()) {
            sessionId = cookies.get(0).split(";")[0];
            System.out.println("Сессия установлена: " + sessionId);
        } else {
            System.out.println("Ошибка: не удалось получить куки от сервера");
            return;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add("Cookie", sessionId);

        User james = new User(3L, "James", "Brown", (byte)22);
        HttpEntity<User> postEntity = new HttpEntity<>(james, headers);

        ResponseEntity<String> responsePost = restTemplate.postForEntity(URL, postEntity, String.class);
        sb.append(responsePost.getBody());
        System.out.println("POST: " + responsePost.getBody());

        User ilya = new User(3L, "Thomas", "Shelby", (byte)22);
        HttpEntity<User> putEntity = new HttpEntity<>(ilya, headers);

        ResponseEntity<String> responsePut = restTemplate.exchange(URL, HttpMethod.PUT, putEntity, String.class);
        sb.append(responsePut.getBody());
        System.out.println("PUT: " + responsePut.getBody());

        HttpEntity<Void> deleteEntity = new HttpEntity<>(headers);
        String deleteUrl = URL + "/3";

        ResponseEntity<String> responseDelete = restTemplate.exchange(deleteUrl, HttpMethod.DELETE, deleteEntity, String.class);
        sb.append(responseDelete.getBody());
        System.out.println("DELETE: " + responseDelete.getBody());

        System.out.println("Итоговый код: " + sb);
    }
}
