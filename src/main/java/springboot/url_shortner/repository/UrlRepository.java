package springboot.url_shortner.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import springboot.url_shortner.entity.UrlMapping;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlMapping,Long> {
    Optional<UrlMapping> findByshortUrl(String shortUrl);

}
