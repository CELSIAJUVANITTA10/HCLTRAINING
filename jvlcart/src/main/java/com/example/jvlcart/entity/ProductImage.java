package com.example.jvlcart.entity;

import jakarta.persistence.*;

@Entity
public class ProductImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String publicId;
    private String url;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public ProductImage(Long id, String publicId, String url) {
        super();
        this.id = id;
        this.publicId = publicId;
        this.url = url;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }


    @ManyToOne()
    @JoinColumn(name = "product_id")
    private  Product product;

    public ProductImage(String url,Product product){
            this.url = "/uploads"+url;
            this.publicId = url;
            this.product= product;
    }


    public ProductImage() {
        super();
        // TODO Auto-generated constructor stub
    }




}
