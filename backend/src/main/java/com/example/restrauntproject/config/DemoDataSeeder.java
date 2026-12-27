package com.example.restrauntproject.config;

import com.example.restrauntproject.entity.Address;
import com.example.restrauntproject.entity.User;
import com.example.restrauntproject.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

/**
 * Ensures the demo account offered by the login page's "Auto-fill Demo" button
 * exists, so a freshly created production database can be logged into straight away.
 */
@Component
public class DemoDataSeeder implements CommandLineRunner {

    static final String DEMO_EMAIL = "alex@flavourfleet.com";
    static final String DEMO_PHONE = "9876543210";

    private final UserRepository userRepository;

    public DemoDataSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.findFirstByEmailIgnoreCaseAndPhoneNumber(DEMO_EMAIL, DEMO_PHONE) != null) {
            return;
        }
        User user = new User();
        user.setName("Alex");
        user.setEmail(DEMO_EMAIL);
        user.setPhoneNumber(DEMO_PHONE);
        user.setVerified(true);

        Address address = new Address();
        address.setStreetLine1("123 Demo Street");
        address.setCountry("India");
        address.setPinCode("560001");
        address.setLatitude(12.9716);
        address.setLongitude(77.5946);
        address.setLabel("Home");
        address.setDefaultAddress(true);
        address.setUser(user);

        user.setAddressList(new ArrayList<>());
        user.getAddressList().add(address);
        userRepository.save(user);
    }
}
