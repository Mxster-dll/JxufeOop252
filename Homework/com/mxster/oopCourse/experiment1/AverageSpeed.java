package com.mxster.oopCourse.experiment1;

public class AverageSpeed {
    public static void main(String[] args) {
        final double KM_PER_MILE = 1.6;

        double distance = 24 * KM_PER_MILE;
        double time = 1 * 40 / 60.0 + 35 / 60.0 / 60.0;
        double speed = distance / time;

        System.out.println("平均速度: " + speed + " km/h");
    }
}
