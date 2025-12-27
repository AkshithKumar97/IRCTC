package org.irctc.service;

import org.irctc.entity.User;

public interface UserService {

    boolean login(User user);

    boolean signUp(User user);
}