package com.halleyx.backend.Controller;

import com.halleyx.backend.model.Dashboard;
import com.halleyx.backend.model.Widget;
import com.halleyx.backend.repository.DashboardRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardRepository repository;

    public DashboardController(DashboardRepository repository) {
        this.repository = repository;
    }

    // Test API
    @GetMapping("/test")
    public String test(){
        return "Dashboard API Working 🚀";
    }

    // Create Dashboard
    @PostMapping
    public Dashboard createDashboard(@RequestBody Dashboard dashboard){
        return repository.save(dashboard);
    }

    // Get All Dashboards
    @GetMapping
    public List<Dashboard> getDashboards(){
        return repository.findAll();
    }

    // Add Widget
    @PostMapping("/{dashboardId}/widget")
    public Dashboard addWidget(@PathVariable String dashboardId,
                               @RequestBody Widget widget){

        Dashboard dashboard = repository.findById(dashboardId).orElseThrow();

        widget.setId(UUID.randomUUID().toString());

        dashboard.getWidgets().add(widget);

        return repository.save(dashboard);
    }

    // Update Widget
    @PutMapping("/{dashboardId}/widget/{widgetId}")
    public Dashboard updateWidget(@PathVariable String dashboardId,
                                  @PathVariable String widgetId,
                                  @RequestBody Widget updatedWidget){

        Dashboard dashboard = repository.findById(dashboardId).orElseThrow();

        for(Widget widget : dashboard.getWidgets()){
            if(widget.getId().equals(widgetId)){
                widget.setX(updatedWidget.getX());
                widget.setY(updatedWidget.getY());
                widget.setWidth(updatedWidget.getWidth());
                widget.setHeight(updatedWidget.getHeight());
                widget.setType(updatedWidget.getType());
                widget.setConfig(updatedWidget.getConfig());
            }
        }

        return repository.save(dashboard);
    }

    // Delete Widget
    @DeleteMapping("/{dashboardId}/widget/{widgetId}")
    public Dashboard deleteWidget(@PathVariable String dashboardId,
                                  @PathVariable String widgetId){

        Dashboard dashboard = repository.findById(dashboardId).orElseThrow();

        dashboard.getWidgets().removeIf(widget -> widget.getId().equals(widgetId));

        return repository.save(dashboard);
    }

}