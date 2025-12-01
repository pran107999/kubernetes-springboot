package com.neogen.bookmarker;

import com.neogen.bookmarker.domain.Bookmark;
import com.neogen.bookmarker.domain.BookmarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final BookmarkRepository repository;
    @Override
    public void run(String... args) throws Exception {

        repository.save(new Bookmark(null, "neogen", "https://neogen.in", Instant.now()));
        repository.save(new Bookmark(null, "openai", "https://openai.com", Instant.now()));
        repository.save(new Bookmark(null, "github", "https://github.com", Instant.now()));
        repository.save(new Bookmark(null, "stackoverflow", "https://stackoverflow.com", Instant.now()));
        repository.save(new Bookmark(null, "spring", "https://spring.io", Instant.now()));
        repository.save(new Bookmark(null, "jetbrains", "https://jetbrains.com", Instant.now()));
        repository.save(new Bookmark(null, "oracle", "https://oracle.com", Instant.now()));
        repository.save(new Bookmark(null, "mozilla", "https://mozilla.org", Instant.now()));
        repository.save(new Bookmark(null, "digitalocean", "https://digitalocean.com", Instant.now()));
        repository.save(new Bookmark(null, "vercel", "https://vercel.com", Instant.now()));
        repository.save(new Bookmark(null, "netlify", "https://netlify.com", Instant.now()));
        repository.save(new Bookmark(null, "reddit", "https://reddit.com", Instant.now()));
        repository.save(new Bookmark(null, "docker", "https://docker.com", Instant.now()));
        repository.save(new Bookmark(null, "kubernetes", "https://kubernetes.io", Instant.now()));
        repository.save(new Bookmark(null, "gradle", "https://gradle.org", Instant.now()));
        repository.save(new Bookmark(null, "maven", "https://maven.apache.org", Instant.now()));
        repository.save(new Bookmark(null, "postgresql", "https://postgresql.org", Instant.now()));
        repository.save(new Bookmark(null, "mysql", "https://mysql.com", Instant.now()));
        repository.save(new Bookmark(null, "aws", "https://aws.amazon.com", Instant.now()));
        repository.save(new Bookmark(null, "gcp", "https://cloud.google.com", Instant.now()));
        repository.save(new Bookmark(null, "azure", "https://azure.microsoft.com", Instant.now()));


    }


}
