package com.mayank.spring_boot_backend.dto;

public class TrainDto {
    private Long id;
    private String name;
    private String trainNumber;
    private String imageUrl;

    public TrainDto() {}

    public TrainDto(Long id, String name, String trainNumber, String imageUrl) {
        this.id = id;
        this.name = name;
        this.trainNumber = trainNumber;
        this.imageUrl = imageUrl;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
