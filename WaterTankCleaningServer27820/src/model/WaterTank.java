/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Mugabo
 */
@Entity
@Table(name = "water_tanks")
public class WaterTank implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tank_id")
    private int tankId;

    @Column(name = "tank_name", nullable = false, length = 100)
    private String tankName;

    @Column(name = "capacity_liters", nullable = false)
    private double capacityLiters;

    @Column(name = "location", nullable = false, length = 200)
    private String location;

    @Column(name = "tank_type", nullable = false, length = 50)
    private String tankType;

    public WaterTank() {
    }

    public WaterTank(String tankName, double capacityLiters,
                     String location, String tankType) {
        this.tankName = tankName;
        this.capacityLiters = capacityLiters;
        this.location = location;
        this.tankType = tankType;
    }

    public int getTankId() {
        return tankId;
    }

    public void setTankId(int tankId) {
        this.tankId = tankId;
    }

    public String getTankName() {
        return tankName;
    }

    public void setTankName(String tankName) {
        this.tankName = tankName;
    }

    public double getCapacityLiters() {
        return capacityLiters;
    }

    public void setCapacityLiters(double capacityLiters) {
        this.capacityLiters = capacityLiters;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTankType() {
        return tankType;
    }

    public void setTankType(String tankType) {
        this.tankType = tankType;
    }
}
