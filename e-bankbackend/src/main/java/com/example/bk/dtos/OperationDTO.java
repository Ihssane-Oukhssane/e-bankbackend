package com.example.bk.dtos;


import com.example.bk.enums.TypeOp;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
public class OperationDTO {
    private Long id;
    private Date operationDate;
    private double montant;
    private TypeOp type;
    private String description;
}
