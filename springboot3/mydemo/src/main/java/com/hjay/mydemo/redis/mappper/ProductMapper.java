package com.hjay.mydemo.redis.mappper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hjay.mydemo.redis.entity.Product;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ProductMapper extends BaseMapper<Product> {


}
