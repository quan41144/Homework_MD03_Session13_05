package ra.hwss1301.service.impl;

import jdk.jshell.spi.ExecutionControl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.hwss1301.exception.UserExistedException;
import ra.hwss1301.model.dto.request.RegisterRequest;
import ra.hwss1301.model.entity.User;
import ra.hwss1301.repository.UserRepository;
import ra.hwss1301.service.UserService;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(RegisterRequest registerRequest) {
        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new UserExistedException("Username " + registerRequest.getFullName() + " already exists");
        }
        User user = User.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .role("USER")
                .fullName(registerRequest.getFullName())
                .build();
        return userRepository.save(user);
    }
}
