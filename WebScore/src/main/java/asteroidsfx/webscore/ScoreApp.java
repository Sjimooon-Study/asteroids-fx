package asteroidsfx.webscore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ScoreApp {
    private Long score = 0L;

    public static void main(String[] args) {
        SpringApplication.run(ScoreApp.class, args);
    }

    @GetMapping("/")
    public String score() {
        return "Current score: " + score;
    }

    @GetMapping("/score")
    public Long score(@RequestParam(value = "points", defaultValue = "1") Long points) {
        score += points;

        return score;
    }
}
