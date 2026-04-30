package springboot.url_shortner.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.url_shortner.config.Base62Util;
import springboot.url_shortner.entity.UrlMapping;
import springboot.url_shortner.repository.UrlRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlService {

//    @Autowired
    private final UrlRepository urlRepository;

    public String shortenUrl(String longUrl){
        UrlMapping urlMapping = new UrlMapping();
        urlMapping.setLongUrl(longUrl);
        urlMapping.setCreatedAt(LocalDateTime.now());

        urlMapping = urlRepository.save(urlMapping);

        String shortUrl = Base62Util.encode(urlMapping.getId());
//        String shortUrl = Base62Util.encode(urlMapping.getLongUrl());
        urlMapping.setShortUrl(shortUrl);
        urlRepository.save(urlMapping);
        return shortUrl;
    }

    public String getOriginalUrl(String shortUrl){
        return urlRepository.findByshortUrl(shortUrl)
                .map(UrlMapping::getLongUrl)
                .orElseThrow(()-> new RuntimeException("URL not found"));
    }
}
