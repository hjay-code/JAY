package com.hjay.mydemo.redis.service.impl;

import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import com.hjay.mydemo.redis.entity.Product;
import com.hjay.mydemo.redis.mappper.ProductMapper;
import com.hjay.mydemo.redis.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;


@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Autowired
    private ProductMapper productMapper;


    @Cacheable(value = "product", key = "'product:' + #id" )
    @Override
    public Product getProductById(Integer id){
        return productMapper.selectById(id);
    }

    @CachePut(value = "product", key = "'product:' + #product.id")
    @Override
    public Product addProduct(Product product) {
        productMapper.insert(product);
        return product;
    }

    @CachePut(value = "product", key = "'product:' + #product.id")
    @Override
    public Product updateProduct(Product product) {
        productMapper.updateById(product);
        return product;
    }

    @CacheEvict(value = "product", key = "'product:' + #id" )
    @Override
    public void deleteProduct(Integer id) {
        productMapper.deleteById(id);
    }

}
