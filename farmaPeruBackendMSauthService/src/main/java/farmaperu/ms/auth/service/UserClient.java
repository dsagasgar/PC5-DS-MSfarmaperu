package farmaperu.ms.auth.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import farmaperu.ms.auth.dto.UsuarioResponse;

@FeignClient(name = "user-service", url = "http://gateway:8080/api/users")
public interface UserClient {

    @GetMapping("/email/{email}")
    UsuarioResponse findByEmail(@PathVariable String email);
}