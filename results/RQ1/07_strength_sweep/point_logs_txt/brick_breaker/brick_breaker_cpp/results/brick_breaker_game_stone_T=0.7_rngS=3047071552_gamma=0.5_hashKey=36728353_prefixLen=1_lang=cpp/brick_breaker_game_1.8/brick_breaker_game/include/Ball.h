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
    // Constructor with default values
    explicit Ball(double x = 0.0, double y = 0.0, double radius = 5.0);
    
    // Move the ball based on its velocity
    void move();
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_radius() const;
    
    // Setters
    void set_position(double x, double y);
    void set_velocity(double vx, double vy);
    void set_radius(double radius);
    
    // Reset ball to initial state
    void reset();
};

#endif // BALL_H