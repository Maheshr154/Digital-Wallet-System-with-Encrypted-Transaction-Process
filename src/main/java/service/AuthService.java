package service;

import dao.UserDAO;
import dao.WalletDAO;
import model.User;
import util.HashUtil;

public class AuthService {

    private UserDAO userDAO = new UserDAO();
    private WalletDAO walletDAO = new WalletDAO();

    // ✅ Register new user (WORKING)
    public boolean register(String name, String email, String password) {

        try {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPasswordHash(HashUtil.hashPassword(password));
            user.setRole("USER");
            user.setKycStatus("PENDING");

            // 🔥 get generated user id
            int userId = userDAO.registerUser(user);

            if (userId > 0) {
                walletDAO.createWallet(userId); // create wallet
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Login user
    public User login(String email, String password) {
        String hashedPassword = HashUtil.hashPassword(password);
        return userDAO.login(email, hashedPassword);
    }
}
