package net.engineeringdigest.journalApp.Service;


import net.engineeringdigest.journalApp.Entity.Quotes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class QuoteService {
    private final static String API="https://api.api-ninjas.com/v1/quotes";

    @Value("${quote-key}")
    private String APIKEY;
    @Autowired
    RestTemplate restTemplate;

    public Quotes getQuote(){
        HttpHeaders header = new HttpHeaders();
        header.set("X-Api-Key",APIKEY);
        header.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<?> entity = new HttpEntity<>(header);

        ResponseEntity<Quotes[]> exchange = restTemplate.exchange(API, HttpMethod.GET, entity, Quotes[].class);

//        assert exchange.getBody() != null;
        return exchange.getBody()[0];
    }

}
