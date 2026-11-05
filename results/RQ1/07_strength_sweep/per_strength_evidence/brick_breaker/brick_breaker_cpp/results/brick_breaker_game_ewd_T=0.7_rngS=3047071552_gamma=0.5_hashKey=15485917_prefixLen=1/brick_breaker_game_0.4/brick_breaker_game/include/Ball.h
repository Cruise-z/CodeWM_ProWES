#ifndef BALL_H
#define BALL_H

class Ball {
private:
    double x_;
    double y_;
    double velocity_x_;
    double velocity_y_;
    double radius_;

public:
    Ball(double x = 0.0, double y = 0.0, double radius = 5.0);
    
    void move();
    void update_position(double dt);
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_radius() const;
    
    // Setters
    void set_x(double x);
    void set_y(double y);
    void set_velocity_x(double vx);
    void set_velocity_y(double vy);
    
    // Utility methods
    void bounce_horizontal();
    void bounce_vertical();
};

#endif // BALL_H