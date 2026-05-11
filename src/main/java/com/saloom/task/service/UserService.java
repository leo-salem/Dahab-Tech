package com.saloom.task.service;

import com.saloom.task.dao.ReviewDao;
import com.saloom.task.dao.UserDao;
import com.saloom.task.exception.AppException;
import com.saloom.task.model.User;
import com.saloom.task.util.Validator;

public class UserService {

    private final UserDao userDao = new UserDao();
    private final ReviewDao reviewDao = new ReviewDao();

    public User authenticate(String username, String password) {
        Validator.requireUsername(username);
        Validator.requirePassword(password);
        User user = userDao.findByCredentials(username, password);
        if (user == null) {
            throw new AppException(401, "Invalid username or password");
        }
        return user;
    }

    public void register(String username, String password) {
        Validator.requireUsername(username);
        Validator.requirePassword(password);
        if (userDao.findByUsername(username) != null) {
            throw new AppException(409, "Username already exists");
        }
        userDao.create(username, password, "USER");
    }

    public void deleteAccount(String username) {
        Validator.requireUsername(username);
        if ("admin".equalsIgnoreCase(username)) {
            throw new AppException(403, "Cannot delete the default admin account");
        }
        reviewDao.deleteByUsername(username);
        userDao.deleteByUsername(username);
    }

    public User findByUsername(String username) {
        return userDao.findByUsername(username);
    }
}
