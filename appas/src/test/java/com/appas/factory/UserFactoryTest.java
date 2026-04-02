package com.appas.factory;

import com.appas.models.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class UserFactoryTest {

    @Test
    void testCreateStudentGeneratesCorrectId() {
        User user = UserFactory.createUser("student", "Test Student", "s@test.com", "pass");
        assertInstanceOf(Student.class, user);
        assertTrue(user.getUserId().startsWith("STU-"));
        assertEquals("Student", user.getRole());
    }

    @Test
    void testCreateTeacherGeneratesCorrectId() {
        User user = UserFactory.createUser("teacher", "Test Teacher", "t@test.com", "pass");
        assertInstanceOf(Teacher.class, user);
        assertTrue(user.getUserId().startsWith("TCH-"));
        assertEquals("Teacher", user.getRole());
    }

    @Test
    void testCreateAdminGeneratesCorrectId() {
        User user = UserFactory.createUser("admin", "Test Admin", "a@test.com", "pass");
        assertInstanceOf(Admin.class, user);
        assertTrue(user.getUserId().startsWith("ADM-"));
        assertEquals("Admin", user.getRole());
    }

    @Test
    void testUnknownRoleThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> UserFactory.createUser("unknown", "X", "x@x.com", "pass"));
    }

    @Test
    void testGenerateIdPreviewDoesNotIncrementCounter() {
        String id1 = UserFactory.generateId("student");
        String id2 = UserFactory.generateId("student");
        assertEquals(id1, id2, "generateId should not increment the counter");
    }
}
