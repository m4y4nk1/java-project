package com.mayank.spring_boot_backend;

import com.mayank.spring_boot_backend.entity.Route;
import com.mayank.spring_boot_backend.entity.Station;
import com.mayank.spring_boot_backend.entity.Train;
import com.mayank.spring_boot_backend.repository.RouteRepository;
import com.mayank.spring_boot_backend.repository.StationRepository;
import com.mayank.spring_boot_backend.repository.TrainRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final TrainRepository trainRepository;
    private final StationRepository stationRepository;
    private final RouteRepository routeRepository;

    public DatabaseSeeder(TrainRepository trainRepository, StationRepository stationRepository, RouteRepository routeRepository) {
        this.trainRepository = trainRepository;
        this.stationRepository = stationRepository;
        this.routeRepository = routeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (stationRepository.count() == 0) {
            
            // Seed Stations (10 Stations)
            Station s1 = new Station(null, "New York Penn Station", "NYP");
            Station s2 = new Station(null, "Washington Union", "WAS");
            Station s3 = new Station(null, "Boston South Station", "BOS");
            Station s4 = new Station(null, "Philadelphia 30th Street", "PHL");
            Station s5 = new Station(null, "Chicago Union Station", "CHI");
            Station s6 = new Station(null, "Los Angeles Union", "LAX");
            Station s7 = new Station(null, "Seattle King Street", "SEA");
            Station s8 = new Station(null, "Denver Union Station", "DEN");
            Station s9 = new Station(null, "Miami Central", "MIA");
            Station s10 = new Station(null, "Atlanta Peachtree", "ATL");
            
            stationRepository.save(s1); stationRepository.save(s2); stationRepository.save(s3);
            stationRepository.save(s4); stationRepository.save(s5); stationRepository.save(s6);
            stationRepository.save(s7); stationRepository.save(s8); stationRepository.save(s9);
            stationRepository.save(s10);

            // Seed Trains (with Public Image URLs)
            Train t1 = new Train(null, "Acela Express", "AC215", "https://images.unsplash.com/photo-1474487548417-781cb71495f3?auto=format&fit=crop&q=80&w=1200");
            Train t2 = new Train(null, "Northeast Regional", "NE99", "https://images.unsplash.com/photo-1515162816999-a0c47dc192f7?auto=format&fit=crop&q=80&w=1200");
            Train t3 = new Train(null, "Coast Starlight", "CS11", "https://images.unsplash.com/photo-1543888769-d75476aeb11b?auto=format&fit=crop&q=80&w=1200");
            Train t4 = new Train(null, "Empire Builder", "EB27", "https://images.unsplash.com/photo-1496262967815-132206202600?auto=format&fit=crop&q=80&w=1200");
            Train t5 = new Train(null, "Silver Meteor", "SM53", "https://images.unsplash.com/photo-1532105956626-9569c03602f6?auto=format&fit=crop&q=80&w=1200");
            Train t6 = new Train(null, "Pacific Surfliner", "PS77", "https://images.unsplash.com/photo-1576778647087-01be9cb6e118?auto=format&fit=crop&q=80&w=1200");
            Train t7 = new Train(null, "Crescent", "CR19", "https://images.unsplash.com/photo-1551061922-b2a6fce8f4a1?auto=format&fit=crop&q=80&w=1200");
            Train t8 = new Train(null, "Texas Eagle", "TE21", "https://images.unsplash.com/photo-1534067341074-124b80e8e9ea?auto=format&fit=crop&q=80&w=1200");
            
            trainRepository.save(t1); trainRepository.save(t2); trainRepository.save(t3);
            trainRepository.save(t4); trainRepository.save(t5); trainRepository.save(t6);
            trainRepository.save(t7); trainRepository.save(t8);
        }

        if (routeRepository.count() < 50) {
            // Generate massive overlapping schedules
            java.util.List<Station> allStations = stationRepository.findAll();
            java.util.List<Train> allTrains = trainRepository.findAll();
            
            String[] statuses = {"ON TIME", "ON TIME", "ON TIME", "DELAYED: 10 MINS", "DELAYED: 25 MINS", "ARRIVING NOW"};
            java.util.Random random = new java.util.Random();
            
            for (Station source : allStations) {
                for (Station dest : allStations) {
                    if (source.getId().equals(dest.getId())) continue;
                    
                    // Create 3 random routes for every permutation of stations!
                    for (int i = 0; i < 3; i++) {
                        Train randomTrain = allTrains.get(random.nextInt(allTrains.size()));
                        String randomStatus = statuses[random.nextInt(statuses.length)];
                        
                        LocalDateTime departure = LocalDateTime.now().plusHours(random.nextInt(24)).plusMinutes(random.nextInt(60));
                        LocalDateTime arrival = departure.plusHours(random.nextInt(12) + 1).plusMinutes(random.nextInt(60));
                        
                        routeRepository.save(new Route(null, randomTrain, source, dest, departure, arrival, randomStatus));
                    }
                }
            }
            System.out.println("Mock Data Seeded Successfully with 200+ Routes!");
        }
    }
}
