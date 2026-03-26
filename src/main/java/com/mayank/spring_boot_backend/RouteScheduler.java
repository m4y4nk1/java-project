package com.mayank.spring_boot_backend;

import com.mayank.spring_boot_backend.entity.Route;
import com.mayank.spring_boot_backend.repository.RouteRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class RouteScheduler {

    private final RouteRepository routeRepository;
    private final Random random = new Random();

    public RouteScheduler(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    // Runs every 10 seconds to simulate real-time status updates
    @Scheduled(fixedRate = 10000)
    public void simulateRealTimeUpdates() {
        List<Route> routes = routeRepository.findAll();
        boolean updated = false;

        for (Route route : routes) {
            // 20% chance to randomly change status
            if (random.nextDouble() > 0.8) {
                String[] statuses = {"ON TIME", "DELAYED: 5 MINS", "DELAYED: 10 MINS", "ARRIVING NOW", "PLATFORM CHANGED"};
                String newStatus = statuses[random.nextInt(statuses.length)];
                route.setStatus(newStatus);
                updated = true;
            }
        }

        if (updated) {
            routeRepository.saveAll(routes);
            System.out.println("Real-time scheduler: Routes status updated!");
        }
    }
}
