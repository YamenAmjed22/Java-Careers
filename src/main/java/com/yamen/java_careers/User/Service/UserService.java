package com.yamen.java_careers.User.Service;

import com.yamen.java_careers.User.Entity.User;

public interface UserService {

    User registration(User user);

    User findByEmail(String email);

}
