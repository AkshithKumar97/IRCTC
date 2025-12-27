package org.irctc.serviceImpli;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.irctc.entity.User;
import org.irctc.service.UserService;
import org.irctc.utils.UserServiceUtils;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class UserServiceImpli implements UserService {

    private User user;

    private UserServiceUtils userServiceUtils;

    public List<User> userList;

    private static final String USER_PATH = "../localDb/User.json";
    ObjectMapper objectMapper = new ObjectMapper();

    public UserServiceImpli(User user) throws IOException {
        this.user = user;
        File file = new File(USER_PATH);
        userList = objectMapper.readValue(file, new TypeReference<List<User>>(){});
    }

    @Override
    public boolean login(User user){
        Optional<User> findUser = userList.stream().filter(user1 -> {
           return user.getUserId().equals(user1.getUserId()) && userServiceUtils.checkPassword(user1.getPassword(),user.getHashPassword());
        }).findFirst();
        return findUser.isPresent();
    }

    @Override
    public boolean signUp(User user){

        try {
            userList.add(user);
            saveUserToFile();
            return true;
        } catch (IOException e) {
            return false;
        }

    }

    public void saveUserToFile() throws IOException {
        File file = new File(USER_PATH);
        objectMapper.writeValue(file,userList);
    }


}
