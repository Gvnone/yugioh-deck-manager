package be.kdg.yugioh.security;

import java.util.Collection;
import java.util.List;

import be.kdg.yugioh.domain.Duelist;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class CustomUser extends User {
    private final int duelistId;
    private final String duelistName;

    private CustomUser(final String username, @Nullable final String password,
                       final Collection<? extends GrantedAuthority> authorities,
                       final int duelistId, final String duelistName) {
        super(username, password, authorities);
        this.duelistId = duelistId;
        this.duelistName = duelistName;
    }

    public int getDuelistId() {
        return duelistId;
    }

    public String getDuelistName() {
        return duelistName;
    }

    public boolean isAdmin() {
        return getAuthorities().stream()
            .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));
    }

    public static CustomUser forDuelist(final Duelist duelist) {
        return new CustomUser(duelist.getEmail(), duelist.getPassword(),
            List.of(new SimpleGrantedAuthority("ROLE_" + duelist.getRole().name())),
            duelist.getId(), duelist.getName());
    }
}
