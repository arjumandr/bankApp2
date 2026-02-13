package com.bankApp.jwtAuth;
//
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import com.bankApp.dao.ClerkDao;
//import com.bankApp.dao.ManagerDao;
//import com.bankApp.entities.Clerk;
//import com.bankApp.entities.Manager;
//
//@Service
//public class BankUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private ManagerDao managerRepository;
//
//    @Autowired
//    private ClerkDao clerkRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username)
//            throws UsernameNotFoundException {
//    	
//    	System.out.println("Trying to load user: " + username);
//
//    	Manager manager = managerRepository.findByManagerEmail(username).orElseThrow(() -> 
//        new UsernameNotFoundException("Manager not found: " + username));
//    
//    	return new SecUser(manager);
//    }
//}
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//import com.bankApp.dao.ClerkDao;
//import com.bankApp.dao.ManagerDao;
//
//@Service
//public class BankUserDetailsService implements UserDetailsService {
//
//    @Autowired
//    private ManagerDao managerRepository;
//
//    @Autowired
//    private ClerkDao clerkRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String username)
//            throws UsernameNotFoundException {
//
//        System.out.println("Trying to load user: " + username);
//
//        // Check manager first
//		return managerRepository.findByManagerEmail(username)
//		                .map(SecUser::new)
//		                .orElseGet(() -> clerkRepository.findByClerkName(username)
//		                        .map(SecUser::new)
//		                        .orElseThrow(() ->
//		                                new UsernameNotFoundException("User not found: " + username)));
//    }
//}


