package com.appas.repository;

import com.appas.factory.UserFactory;
import com.appas.models.User;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    private final UserRepository repo = UserRepository.getInstance();

    @Test
    void testDemoUsersPreloaded() {
        assertTrue(repo.exists("student@appas.edu"));
        assertTrue(repo.exists("teacher@appas.edu"));
        assertTrue(repo.exists("admin@appas.edu"));
    }

    @Test
    void testAuthenticateSuccess() {
        assertTrue(repo.authenticate("student@appas.edu", "password"));
    }

    @Test
    void testAuthenticateWrongPassword() {
        assertFalse(repo.authenticate("student@appas.edu", "wrongpass"));
    }

    @Test
    void testAuthenticateUnknownEmail() {
        assertFalse(repo.authenticate("nobody@x.com", "password"));
    }

    @Test
    void testSaveAndFindUser() {
        User u = UserFactory.createUser("student", "New User", "new@test.com", "pass123");
        repo.save(u);
        assertTrue(repo.exists("new@test.com"));
        assertTrue(repo.findByEmail("new@test.com").isPresent());
    }
}
