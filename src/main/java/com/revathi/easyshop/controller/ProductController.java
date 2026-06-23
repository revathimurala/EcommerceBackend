package com.revathi.easyshop.controller;


import com.revathi.easyshop.dto.ProductDto;
import com.revathi.easyshop.entity.Product;
import com.revathi.easyshop.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
  private final IProductService iProductService;
  @GetMapping
  public List<ProductDto> getProducts() {

    return iProductService.getProducts();

  }

}
