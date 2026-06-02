package com.example.demo.service;

import com.example.demo.dto.ProductInfoDto;
import com.example.demo.model.Product;
import org.springframework.stereotype.Service;
import com.example.demo.dto.ArticleRequestDto;
import com.example.demo.dto.ArticleResponseDto;
import com.example.demo.model.Article;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ArticleService {
    private final Map<Long, Article> articles = new ConcurrentHashMap<>();
    private final Map<String, Article> articlesByTitle = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final ProductService productService;

    public ArticleService(ProductService productService) {
        this.productService = productService;
    }

    public List<ArticleResponseDto> getAllArticles() {
        return articles.values().stream()
                .map(this::toResponseDto)
                .toList();
    }

    public ArticleResponseDto getArticleById(Long id) {
        Article article = articles.get(id);
        if (article == null) {
            throw new RuntimeException("Статья с id=" + id + "не найдена");
        }
        return toResponseDto(article);
    }

    public ArticleResponseDto getArticleByTitle(String title) {
        Article article = articlesByTitle.get(title);
        if (article == null) {
            throw new RuntimeException("Статья с title=" + title + "не найдена");
        }
        return toResponseDto(article);
    }

    public ArticleResponseDto createArticle(ArticleRequestDto request) {
        if (articlesByTitle.containsKey(request.getTitle())) {
            throw new RuntimeException("Статья с заголовком '" + request.getTitle() + "' уже есть");
        }

        Product product = productService.findProductByName(request.getProductName());
        if (product == null) {
            throw new RuntimeException("Продукт с названием: " + request.getProductName() + "не найден");
        }

        if (product.getArticle() != null) {
            throw new RuntimeException("Продукт '" + request.getProductName() +
                    "' уже имеет ссылку на статью: " + product.getArticle().getTitle());
        }

        Article article = new Article();
        article.setId(idGenerator.getAndIncrement());
        article.setTitle(request.getTitle());
        article.setReadTime(request.getReadTime());
        article.setDescription(request.getDescription());
        article.setPlantFamily(request.getPlantFamily());
        article.setProduct(product);

        product.setArticle(article);

        articles.put(article.getId(), article);
        articlesByTitle.put(article.getTitle(), article);

        return toResponseDto(article);
    }

    public void deleteArticle(Long id) {
        Article article = articles.get(id);
        if (article == null) {
            throw new RuntimeException("Статья с id=" + id + "не найдена");
        }

        Product product = article.getProduct();
        if (product != null) {
            product.setArticle(null);
        }

        articlesByTitle.remove(article.getTitle());
        articles.remove(id);
    }

    public void deleteArticleByTitle(String title) {
        Article article = articlesByTitle.get(title);
        if (article == null) {
            throw new RuntimeException("Статья с title=" + title + "не найдена");
        }
        deleteArticle(article.getId());
    }

    private ProductInfoDto toProductShortInfo(Product product) {
        if (product == null) return null;
        return new ProductInfoDto(
                product.getId(),
                product.getName(),
                product.getPrice()
        );
    }

    private ArticleResponseDto toResponseDto(Article article) {
        return new ArticleResponseDto(
                article.getId(),
                article.getTitle(),
                article.getReadTime(),
                article.getDescription(),
                article.getPlantFamily(),
                toProductShortInfo(article.getProduct())
        );
    }
}