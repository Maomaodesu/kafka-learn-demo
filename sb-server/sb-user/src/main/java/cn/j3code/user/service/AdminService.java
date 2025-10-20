package cn.j3code.user.service;

/**
 * @author <a href="https://j3code.cn">J3code</a>
 * @package cn.j3code.user.service
 * @createTime 2023/7/11 - 22:07
 * @description
 */
public interface AdminService {
    String adminLogin(String username, String password);

    void logOut();

}
