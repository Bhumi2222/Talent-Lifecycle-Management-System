package com.interview.service;

import com.interview.dao.LoginRequestDao;
import com.interview.dao.LoginResponseDao;

public interface AuthService {
    LoginResponseDao login(LoginRequestDao request);
}

