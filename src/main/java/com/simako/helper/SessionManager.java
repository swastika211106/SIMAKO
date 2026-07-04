package com.simako.helper;

import com.simako.model.User;

public class SessionManager {
    private static User currentUser;

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void logout() {
        currentUser = null;
    }
    
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public static boolean isSuperAdmin() {
        return currentUser != null && "Super Admin".equals(currentUser.getRole());
    }

    public static boolean isPengurus() {
        return currentUser != null && "Pengurus".equals(currentUser.getRole());
    }

    public static boolean isAnggota() {
        return currentUser != null && "Anggota".equals(currentUser.getRole());
    }
}
