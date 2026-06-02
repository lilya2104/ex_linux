package com.example.demo.service;

import com.example.demo.dto.ArticleInfoDto;
import com.example.demo.dto.ProductRequestDto;
import com.example.demo.dto.ProductResponseDto;
import com.example.demo.model.Article;
import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
    private final Map<Long, Product> products = new ConcurrentHashMap<>();
    private final Map<String, Product> productsByName = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<ProductResponseDto> getAllProducts() {
        return products.values().stream()
                .map(this::toResponseDto)
                .toList();
    }

    public ProductResponseDto getProductById(Long id) {
        Product product = products.get(id);
        if (product == null) {
            throw new RuntimeException("Продукт с id=" + id + "не найден");
        }
        return toResponseDto(product);
    }

    public Product findProductByName(String name) {
        Product product = productsByName.get(name);
        if (product == null) {
            throw new RuntimeException("Продукт с name=" + name + "не найден");
        }
        return product;
    }

    public ProductResponseDto getProductByName(String name) {
        Product product = productsByName.get(name);
        if (product == null) {
            throw new RuntimeException("Product not found with name: " + name);
        }
        return toResponseDto(product);
    }

    public ProductResponseDto createProduct(ProductRequestDto request) {
        if (productsByName.containsKey(request.getName())) {
            throw new RuntimeException("Продукт '" + request.getName() + "' уже есть");
        }

        Product product = new Product();
        product.setId(idGenerator.getAndIncrement());
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setArticle(null);

        products.put(product.getId(), product);
        productsByName.put(product.getName(), product);

        return toResponseDto(product);
    }

    public void deleteProduct(Long id) {
        Product product = products.get(id);
        if (product == null) {
            throw new RuntimeException("Продукт с id=" + id + "не найден");
        }

        if (product.getArticle() != null) {
            throw new RuntimeException("Нельзя удалить продукт, которого есть статья. " +
                    "Сначала удалите статью: " + product.getArticle().getTitle());
        }

        productsByName.remove(product.getName());
        products.remove(id);
    }

    public void deleteProductByName(String name) {
        Product product = productsByName.get(name);
        if (product == null) {
            throw new RuntimeException("Продукт с name=" + name + "не найден");
        }
        deleteProduct(product.getId());
    }

    private ArticleInfoDto toArticleShortInfo(Article article) {
        if (article == null) return null;
        return new ArticleInfoDto(
                article.getId(),
                article.getTitle(),
                article.getReadTime()
        );
    }

    private ProductResponseDto toResponseDto(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getDescription(),
                toArticleShortInfo(product.getArticle())
        );
    }
}
