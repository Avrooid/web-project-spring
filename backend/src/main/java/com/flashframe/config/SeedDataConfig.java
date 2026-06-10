package com.flashframe.config;

import com.flashframe.entity.Booking;
import com.flashframe.entity.BookingStatus;
import com.flashframe.entity.ContactMessage;
import com.flashframe.entity.Role;
import com.flashframe.entity.RoleName;
import com.flashframe.entity.Review;
import com.flashframe.entity.ServiceEntity;
import com.flashframe.entity.User;
import com.flashframe.repository.BookingRepository;
import com.flashframe.repository.ContactMessageRepository;
import com.flashframe.repository.RoleRepository;
import com.flashframe.repository.ReviewRepository;
import com.flashframe.repository.ServiceRepository;
import com.flashframe.repository.UserRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class SeedDataConfig {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final BookingRepository bookingRepository;
    private final ReviewRepository reviewRepository;
    private final ContactMessageRepository contactMessageRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedUsers() {
        return args -> {
            Role userRole = roleRepository.findByName(RoleName.USER)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.USER).build()));

            Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                    .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ADMIN).build()));

            if (!userRepository.existsByEmailIgnoreCase("admin@flashframe.local")) {
                userRepository.save(User.builder()
                        .name("FlashFrame Admin")
                        .email("admin@flashframe.local")
                        .phone("+7 (900) 000-00-01")
                        .password(passwordEncoder.encode("Admin123!"))
                        .roles(Set.of(adminRole, userRole))
                        .build());
            }

            if (!userRepository.existsByEmailIgnoreCase("user@flashframe.local")) {
                userRepository.save(User.builder()
                        .name("Demo User")
                        .email("user@flashframe.local")
                        .phone("+7 (900) 000-00-02")
                        .password(passwordEncoder.encode("User123!"))
                        .roles(Set.of(userRole))
                        .build());
            }

            if (serviceRepository.count() == 0) {
                ServiceEntity portrait = serviceRepository.save(ServiceEntity.builder()
                        .title("Портретная съемка")
                        .description("Индивидуальная студийная фотосессия с мягким светом и подбором образа.")
                        .price(new BigDecimal("6500"))
                        .durationMinutes(60)
                        .imageUrl("https://images.unsplash.com/photo-1494790108377-be9c29b29330?auto=format&fit=crop&w=900&q=80")
                        .build());

                ServiceEntity family = serviceRepository.save(ServiceEntity.builder()
                        .title("Семейная фотосессия")
                        .description("Теплая съемка для семьи в интерьерной студии с несколькими зонами.")
                        .price(new BigDecimal("8900"))
                        .durationMinutes(90)
                        .imageUrl("https://images.unsplash.com/photo-1511895426328-dc8714191300?auto=format&fit=crop&w=900&q=80")
                        .build());

                serviceRepository.save(ServiceEntity.builder()
                        .title("Love Story")
                        .description("Романтическая съемка для пары с художественной ретушью лучших кадров.")
                        .price(new BigDecimal("7800"))
                        .durationMinutes(75)
                        .imageUrl("https://images.unsplash.com/photo-1524504388940-b1c1722653e1?auto=format&fit=crop&w=900&q=80")
                        .build());

                bookingRepository.save(Booking.builder()
                        .serviceId(portrait.getId())
                        .serviceName(portrait.getTitle())
                        .clientName("Анна Смирнова")
                        .phone("+7 (912) 123-45-67")
                        .email("anna@example.com")
                        .bookingDate(LocalDate.now().plusDays(7))
                        .comment("Нужна вечерняя запись и мягкий свет.")
                        .status(BookingStatus.NEW)
                        .build());

                bookingRepository.save(Booking.builder()
                        .serviceId(family.getId())
                        .serviceName(family.getTitle())
                        .clientName("Игорь Петров")
                        .phone("+7 (922) 555-11-22")
                        .email("igor@example.com")
                        .bookingDate(LocalDate.now().plusDays(10))
                        .comment("Будем с ребенком 5 лет.")
                        .status(BookingStatus.NEW)
                        .build());
            }

            if (reviewRepository.count() == 0) {
                reviewRepository.save(Review.builder()
                        .authorName("Мария")
                        .rating(5)
                        .text("Очень спокойная атмосфера, фотографии отдали быстро и результат получился именно таким, как я хотела.")
                        .approved(true)
                        .build());

                reviewRepository.save(Review.builder()
                        .authorName("Дмитрий")
                        .rating(5)
                        .text("Удобно оформил заявку через сайт, в студии помогли с позированием и выбором фона.")
                        .approved(true)
                        .build());

                reviewRepository.save(Review.builder()
                        .authorName("Ольга")
                        .rating(4)
                        .text("Понравилась семейная съемка и доброжелательная команда, ребенок чувствовал себя комфортно.")
                        .approved(true)
                        .build());
            }

            if (contactMessageRepository.count() == 0) {
                contactMessageRepository.save(ContactMessage.builder()
                        .name("Тестовый клиент")
                        .email("hello@example.com")
                        .phone("+7 (900) 111-22-33")
                        .message("Хочу уточнить доступные даты для семейной съемки в ближайшие выходные.")
                        .build());
            }
        };
    }
}
