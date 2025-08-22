package co.com.bancolombia.model.usuarios.gateways;

import co.com.bancolombia.model.usuarios.User;
import reactor.core.publisher.Mono;


public interface UserRepository {

    Mono<User> save (User user);
}
