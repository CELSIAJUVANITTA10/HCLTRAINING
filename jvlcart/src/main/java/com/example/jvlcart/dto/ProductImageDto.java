package com.example.jvlcart.dto;

public class ProductImageDto {

    public String getUrl() {
        return url;
    }

    public ProductImageDto(String url) {
        this.url = url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    private  String url;
}
