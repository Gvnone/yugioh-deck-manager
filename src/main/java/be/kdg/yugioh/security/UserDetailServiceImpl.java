package be.kdg.yugioh.security;

import be.kdg.yugioh.repository.DuelistRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailServiceImpl implements UserDetailsService {
    private final DuelistRepository duelistRepository;

    public UserDetailServiceImpl(final DuelistRepository duelistRepository) {
        this.duelistRepository = duelistRepository;
    }

    @Override
    public UserDetails loadUserByUsername(final String username)
        throws UsernameNotFoundException {
        return duelistRepository.findByEmail(username)
            .map(CustomUser::forDuelist)
            .orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
