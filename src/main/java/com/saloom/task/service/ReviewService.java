package com.saloom.task.service;

import com.saloom.task.dao.ProductDao;
import com.saloom.task.dao.ReviewDao;
import com.saloom.task.exception.AppException;
import com.saloom.task.model.Product;
import com.saloom.task.model.Review;
import com.saloom.task.util.Validator;

import java.util.List;

public class ReviewService {

    private final ReviewDao reviewDao = new ReviewDao();
    private final ProductDao productDao = new ProductDao();

    public List<Review> getReviewsForProduct(int productId) {
        return reviewDao.findByProduct(productId);
    }

    public int countForProduct(int productId) {
        return reviewDao.countByProduct(productId);
    }

    public int deleteOwnReview(String reviewIdRaw, String username) {
        int id = Validator.requirePositiveInt(reviewIdRaw, "id");
        Validator.requireUsername(username);
        Review review = reviewDao.findById(id);
        if (review == null) {
            throw new AppException(404, "Review not found");
        }
        if (!review.getUsername().equals(username)) {
            throw new AppException(403, "You can only delete your own reviews");
        }
        if (!reviewDao.deleteByIdAndUsername(id, username)) {
            throw new AppException(404, "Review not found");
        }
        return review.getProductId();
    }

    public void addReview(String productIdRaw, String username, String comment) {
        Validator.requireUsername(username);
        Validator.requireLength(comment, "comment", 2, 500);
        int productId = Validator.requirePositiveInt(productIdRaw, "productId");
        Product product = productDao.findById(productId);
        if (product == null) {
            throw new AppException(404, "Product not found");
        }
        reviewDao.create(productId, username, comment.trim());
    }
}
