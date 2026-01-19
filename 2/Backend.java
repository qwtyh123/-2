package lab2;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseListener;

import javax.swing.*;


public class Backend {
    double first_procent;
    double first_volume;
    double second_percent;
    double second_volume;

    public void setNP(double n_p) {
        second_percent = n_p;
        return;
    }

    public Backend() {
        first_procent = 96.6;
        first_volume = 0;
        second_percent = 40;
        second_volume = 0;
    }

    public Backend(double f_p, double f_v, double n_p){
        this.first_procent = f_p;
        this.first_volume = f_v;
        this.second_percent = n_p;
    }

    public double FindNeedWasser() {
        if (this.need_percent == 0) {
            throw ExceptionWasser;
        }
        this.second_volume = (this.first_procent / this.second_percent - 1) * this.first_volume;
        return this.second_volume;
    }

    public double getFullVol() {
        return this.first_volume + this.second_volume;
    }
}