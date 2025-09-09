package com.example.NewMock.controller;

import com.example.NewMock.model.RequestDTO;
import com.example.NewMock.model.ResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Random;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);
    private ObjectMapper mapper = new ObjectMapper();

    @PostMapping(
            value = "/info/postBalances",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    public Object postBalances(@RequestBody RequestDTO requestDTO) {
        try {
            String clientId = requestDTO.getClientId();
            char firstDigit = clientId.charAt(0);
            String currency;
            BigDecimal maxLimit;
            BigDecimal balance;
            switch (firstDigit) {
                case '8':
                    currency = "US";
                    maxLimit = new BigDecimal(2000);
                    balance = new BigDecimal(new Random().nextInt(2000));
                    break;
                case '9':
                    currency = "EU";
                    maxLimit = new BigDecimal(1000);
                    balance = new BigDecimal(new Random().nextInt(1000));
                    break;
                default:
                    currency = "RUB";
                    maxLimit = new BigDecimal(10000);
                    balance = new BigDecimal(new Random().nextInt(10000));
            }

            ResponseDTO responseDTO = new ResponseDTO(
                    requestDTO.getRqUID(),
                    clientId,
                    requestDTO.getAccount(),
                    currency,
                    balance,
                    maxLimit
            );

            log.error("******** RequestDTO ********" +
                    mapper.writerWithDefaultPrettyPrinter().writeValueAsString(requestDTO));
            log.error("********* ResponseDto ********" +
                    mapper.writerWithDefaultPrettyPrinter().writeValueAsString(responseDTO));
            return responseDTO;
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
