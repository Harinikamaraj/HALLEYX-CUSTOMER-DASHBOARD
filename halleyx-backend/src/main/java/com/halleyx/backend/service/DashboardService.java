package com.halleyx.backend.service;

import com.halleyx.backend.model.Dashboard;
import com.halleyx.backend.repository.DashboardRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    private final DashboardRepository repository;

    public DashboardService(DashboardRepository repository) {
        this.repository = repository;
    }

    public Dashboard saveDashboard(Dashboard dashboard){
        return repository.save(dashboard);
    }

    public List<Dashboard> getDashboards(){
        return repository.findAll();
    }
}