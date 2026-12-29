//package com.example.tvmmicreoservices_orderservice.service;
//
//
//import com.example.tvmmicreoservices_orderservice.cleint.FeignInventryService;
//import com.example.tvmmicreoservices_orderservice.dto.Inventory;
//import org.springframework.http.HttpStatusCode;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestClient;
//import org.springframework.web.client.RestTemplate;
//
//@Service
//
//public class OrderService {
//
////
////    private final RestTemplate restTemplate;
////
////    //rest client
////    private final RestClient restClient;
////
////    public OrderService(RestTemplate restTemplate, RestClient restClient) {
////        this.restTemplate = restTemplate;
////        this.restClient = restClient;
////    }
////
////
////    public String placeOrder(String productId) {
//
//    //rest template(legacy)
//
//  /*   String response = restTemplate.getForObject("http://localhost:8081/inventry/" + productId,//Order Service waits until Inventory Service sends its response
//
//                String.class
//
//     );
//*/
//
//    //rest client code
//  /*   String response =   restClient.get()
//                .uri("http://localhost:8081/inventry/{productId}",productId)//request ekkadiki pampinchali?
//                .retrieve()//Request pampinchu, server nunchi vachina HTTP response ni retrieve cheyyadaniki ready avvu
//                .body(String.class);*/
//
////        ResponseEntity<Inventory> entity = restClient.get()
////                .uri("http://localhost:8081/inventry/{productId}", productId)
////                .retrieve()
////                .toEntity(Inventory.class);//Returns complete ResponseEntity.
////
////        System.out.println(entity.getStatusCode());
////        System.out.println(entity.getBody());
////
////
////        updateInventry(entity.getBody());
////
////
////        return
////                //"IN STOCK".equals(entity.getBody()) ?
////
////                entity.getBody() != null && entity.getBody().getQuantity() > 0 ?
////                        "order placed successfully" :
////
////                        "product out of stock";
////
////        // return "order placed";
////
////    }
//
// /*   private void updateInventry(Inventory inventory) {
//
//        inventory.setQuantity(inventory.getQuantity() - 1);
//        restClient.post()
//                .uri("http://localhost:8081/inventry")
//                .body(inventory)
//                .retrieve()
//                .onStatus(HttpStatusCode::is4xxClientError.(request,response))
//                throw
//
//                .toBodilessEntity();
//    }*/
//
//
//    //feign it is modern (to cominicate with other servicess synchroniusly)
//
//    private final FeignInventryService feignInventryService;
//
//
//    public OrderService(FeignInventryService feignInventryService) {
//        this.feignInventryService = feignInventryService;
//    }
//
//    public String placeOrder(Long productId) {
//
//        Inventory inventory = feignInventryService.getInventry(productId);
//
//        updateInventory(inventory);
//
//        return inventory.getQuantity() > 0 ?
//                "order placed successfully" :
//                "product out of stock";
//    }
//
//    private void updateInventory(Inventory inventory) {
//        inventory.setQuantity(inventory.getQuantity()-1);
//
//    }
//
//}
//
//
///*Ikkada Order Service enduku wait chesthundi?
//getForObject() method ki two responsibilities unnayi:
//        1. Inventory Service ki HTTP request pampinchali.
//        2. Inventory Service response receive chesukovali.
//Response receive ayye varaku getForObject() method complete avvadu.
//
//So OrderService ee line daggara wait chesthundi.
//Synchronous waiting point*/




package com.example.tvmmicreoservices_orderservice.service;

import com.example.tvmmicreoservices_orderservice.cleint.FeignInventryService;
import com.example.tvmmicreoservices_orderservice.dto.Inventory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final FeignInventryService feignInventryService;

    public OrderService(FeignInventryService feignInventryService) {
        this.feignInventryService = feignInventryService;
    }

    public String placeOrder(Long productId) {

        // Step 1: Get inventory details
        Inventory inventory = feignInventryService.getInventry(productId);

        // Step 2: Check stock availability
        if (inventory == null || inventory.getQuantity() <= 0) {
            return "product out of stock";
        }

        // Step 3: Reduce quantity
        inventory.setQuantity(inventory.getQuantity() - 1);

        // Step 4: Update inventory in Inventory Service
        feignInventryService.updateInventory(inventory);

        // Step 5: Return response
        return "order placed successfully";
    }
}