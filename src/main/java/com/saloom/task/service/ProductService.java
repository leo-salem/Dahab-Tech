package com.saloom.task.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.saloom.task.dao.ProductDao;
import com.saloom.task.exception.AppException;
import com.saloom.task.model.Product;
import com.saloom.task.util.RedisUtil;
import com.saloom.task.util.Validator;
import redis.clients.jedis.Jedis;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class ProductService {

    private static final Logger LOG = Logger.getLogger(ProductService.class.getName());
    private static final String CACHE_KEY = "products:all";
    private static final int CACHE_TTL = 60;

    private final ProductDao productDao = new ProductDao();
    private final Gson gson = new Gson();

    public List<Product> getAllProducts() {
        try (Jedis jedis = RedisUtil.getJedis()) {
            String cached = jedis.get(CACHE_KEY);
            if (cached != null) {
                LOG.info("Products served from Redis cache");
                Type type = new TypeToken<ArrayList<Product>>() {}.getType();
                return gson.fromJson(cached, type);
            }
            LOG.info("Products loaded from MySQL");
            List<Product> products = productDao.findAll();
            jedis.setex(CACHE_KEY, CACHE_TTL, gson.toJson(products));
            return products;
        }
    }

    public Product getProductById(int id) {
        Product product = productDao.findById(id);
        if (product == null) {
            throw new AppException(404, "Product not found");
        }
        return product;
    }

    public void addProduct(String item, String priceRaw, String description) {
        Validator.requireLength(item, "item", 2, 255);
        float price = Validator.requirePositiveFloat(priceRaw, "price");
        if (description != null && description.length() > 1000) {
            throw new AppException(400, "description is too long");
        }
        productDao.create(item.trim(), price, description == null ? "" : description.trim());
        invalidateCache();
    }

    public void deleteProduct(String idRaw) {
        int id = Validator.requirePositiveInt(idRaw, "id");
        boolean removed = productDao.delete(id);
        if (!removed) {
            throw new AppException(404, "Product not found");
        }
        invalidateCache();
    }

    private void invalidateCache() {
        try (Jedis jedis = RedisUtil.getJedis()) {
            jedis.del(CACHE_KEY);
        }
    }
}
