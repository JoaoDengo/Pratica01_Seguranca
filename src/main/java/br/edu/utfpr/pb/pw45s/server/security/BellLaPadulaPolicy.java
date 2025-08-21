package br.edu.utfpr.pb.pw45s.server.security;

import br.edu.utfpr.pb.pw45s.server.model.Product;
import br.edu.utfpr.pb.pw45s.server.model.User;
import org.springframework.stereotype.Component;

@Component
public class BellLaPadulaPolicy {

    public boolean canRead(User user, Product product) {
        return user.getClearence().ordinal() >= product.getClearence().ordinal();
    }

    public boolean canWrite(User user, Product product) {
        return user.getClearence().ordinal() <= product.getClearence().ordinal();
    }
}

