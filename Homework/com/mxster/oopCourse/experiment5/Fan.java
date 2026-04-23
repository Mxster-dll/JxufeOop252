package com.mxster.oopCourse.experiment5;

public class Fan {
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    private int speed = SLOW;
    private boolean on = false;
    private double radius = 5;
    private String color = "blue";

    public Fan() {
    }

    @Override
    public String toString() {
        if (on) {
            String[] speedText = { "低速", "中速", "高速" };
            return String.format("""
                    风扇：
                        速度：%s
                        颜色：%s
                        半径：%.1f
                        """, speedText[speed - 1], color, radius);
        } else {
            return String.format("""
                    风扇：
                        fan in off
                        颜色：%s
                        半径：%.1f
                        """, color, radius);
        }
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public boolean isOn() {
        return on;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}
