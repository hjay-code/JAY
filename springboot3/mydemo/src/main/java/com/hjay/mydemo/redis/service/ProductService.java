package com.hjay.mydemo.redis.service;

import com.baomidou.mybatisplus.spring.service.IService;
import com.hjay.mydemo.redis.entity.Product;

public interface ProductService extends IService<Product> {

    Product getProductById(Integer id);


    Product addProduct(Product product);


    Product updateProduct(Product product);

    void  deleteProduct(Integer id);
}
