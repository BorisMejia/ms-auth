package co.com.bancolombia.model.usuarios;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
//import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Usuario {

    private UUID id;
    private String name;
    private String last_name;
    private LocalDate birthday;
    private String address;
    private String phone;
    private String email;
    private Double base_salary;


}
