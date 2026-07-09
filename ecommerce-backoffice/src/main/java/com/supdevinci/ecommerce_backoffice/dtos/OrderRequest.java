package com.supdevinci.ecommerce_backoffice.dtos;

import lombok.Data;

@Data
public class OrderRequest {
    private Long productId;
    private int quantite;
}