package com.hjay.mydemo.redis.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("Product")
public class Product {

    @TableId
    private Integer id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
}
