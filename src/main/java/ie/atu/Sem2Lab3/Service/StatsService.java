package ie.atu.Sem2Lab3.Service;

import org.springframework.stereotype.Service;

@Service
public class StatsService {
    public double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }
}

