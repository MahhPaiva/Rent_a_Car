package br.com.unipaulistana.rentacar.backend.presentation;

import br.com.unipaulistana.rentacar.backend.domainmodel.User;
import br.com.unipaulistana.rentacar.backend.dtos.UserDTO;
import br.com.unipaulistana.rentacar.backend.service.UserService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.stream.Collectors;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostConstruct
    public void generateData(){
        System.out.println("Starting data generation");
        for(int i = 0; i < 100; i++){
            this.userService.save(User.builder()
                    .name("Nome " + i)
                    .email("Email@user.com" + i)
                    .password("123456789")
                    .build()

            );
        }

        this.userService.save(User.builder()
                .name("Mariaa")
                .email("maria@user.com")
                .password("010203")
                .build()
        );
    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAllUsers(){
        return ResponseEntity.ok(this.userService.findAll()
            .stream()
            .map(UserDTO::fromEntity)
            .collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}")
    public UserDTO findById(@PathVariable Long id){
        return this.userService.findById(id)
                .map(user ->
                        ResponseEntity.ok(UserDTO.fromEntity(user)
                        )
                )
                .orElseGet( () ->
                        ResponseEntity.notFound().build()
                ).getBody();
    }
}
