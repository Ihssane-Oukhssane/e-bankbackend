package com.example.bk.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CompteCourantDTO extends CompteBancaireDTO {
    private double decouvert; // ✅ Spécifique au compte courant
}
