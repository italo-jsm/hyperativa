package com.hyperativa.backend.api;

import com.hyperativa.backend.api.request.CreateCardRequest;
import com.hyperativa.backend.api.response.CardExistsResponse;
import com.hyperativa.backend.service.CardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/card")
@RequiredArgsConstructor
@Slf4j
public class CardController {

    private final CardService cardService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        log.info("Received file: {}", file.getOriginalFilename());

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please select a file to upload.");
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null || !fileName.endsWith(".txt")) {
            return ResponseEntity.badRequest().body("Only .txt files are allowed.");
        }

        try {
            cardService.handleBatchFileUpload(file);
            log.info("File content type: {}", file.getContentType());
            log.info("File size: {} bytes", file.getSize());

            String message = "You successfully uploaded '" + file.getOriginalFilename() + "'";
            return ResponseEntity.ok(message);

        } catch (Exception e) {
            log.error("Failed to upload file '{}'", file.getOriginalFilename(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to upload file: " + e.getMessage());
        }
    }

    @PostMapping("/new")
    public ResponseEntity<Void> createSystemUser(@RequestBody CreateCardRequest createCardRequest){
        log.info("Creating new card");
        String createdCard = cardService.saveCard(createCardRequest.getCardNumber());

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdCard)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    @GetMapping("/exists")
    public ResponseEntity<CardExistsResponse> cardExists(@RequestParam("cardNumber") String cardNumber){
        return cardService.cardExists(cardNumber).map(it -> {
            CardExistsResponse response = new CardExistsResponse();
            response.setCardId(it);
            return ResponseEntity.ok(response);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

}


