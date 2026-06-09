package ra.hwss1301.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.hwss1301.model.dto.request.RegisterRequest;
import ra.hwss1301.model.dto.response.ApiDataResponse;
import ra.hwss1301.model.entity.User;
import ra.hwss1301.service.UserService;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @PostMapping("/test")
    public String test() {
        return "Đăng nhập thành công";
    }
    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<User>> register(@Valid @RequestBody RegisterRequest registerRequest) {
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Tạo người dùng mới thành công!",
                userService.registerUser(registerRequest),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
