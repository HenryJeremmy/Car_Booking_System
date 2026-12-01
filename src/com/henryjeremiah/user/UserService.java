package com.henryjeremiah.user;


import java.util.UUID;

public class UserService {
    private final UserDao userDao = new UserDao();

    public User[] getUsers() {

        return userDao.getUsers();
    }

    public User getUserById(UUID userId) {
        for (User user : userDao.getUsers()) {
            if (user.getUserID().equals(userId)) {
                return user;
            }
        }
        throw new IllegalArgumentException("user with id: " + userId + " not Found.");
    }

}
