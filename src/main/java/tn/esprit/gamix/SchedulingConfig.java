package tn.esprit.gamix;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import tn.esprit.gamix.Services.GamixServiceImp;

@Configuration
@EnableScheduling
public class SchedulingConfig {

    @Autowired
    private GamixServiceImp service;

    @Scheduled(fixedRate = 20000) // toutes les 20 secondes
    public void scheduleChaineOrdering() {
        service.ordonnerChaines();
    }
}