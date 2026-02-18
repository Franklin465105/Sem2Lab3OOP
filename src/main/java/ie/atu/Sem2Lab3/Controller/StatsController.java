package ie.atu.Sem2Lab3.Controller;

import ie.atu.Sem2Lab3.Service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stats")
public class StatsController
{
    private final StatsService statsService;

    public StatsController(StatsService statsService)
    {
        this.statsService = statsService;
    }

    @GetMapping("/average")
    public ResponseEntity<?> calculateAverage(@RequestParam int a, int b, int c)
    {

        if (a < 0 || b < 0 || c < 0 || a > 1000 || b > 1000 || c > 1000)
        {
            return ResponseEntity.badRequest().body("Values must be between 0 and 1000");
        }
        double result = statsService.average(a, b, c);
        return ResponseEntity.ok(result);
    }
}
