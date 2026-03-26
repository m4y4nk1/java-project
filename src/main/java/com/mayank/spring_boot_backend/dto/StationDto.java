package com.mayank.spring_boot_backend.dto;

public class StationDto {
    private Long id;
    private String name;
    private String locationCode;

    public StationDto() {}

    public StationDto(Long id, String name, String locationCode) {
        this.id = id;
        this.name = name;
        this.locationCode = locationCode;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocationCode() { return locationCode; }
    public void setLocationCode(String locationCode) { this.locationCode = locationCode; }
}
