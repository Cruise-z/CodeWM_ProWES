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
    explicit Ball(double x = 0.0, double y = 0.0, double velocity_x = 0.0, 
                  double velocity_y = 0.0, double radius = 1.0);
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_velocity_x() const;
    double get_velocity_y() const;
    double get_radius() const;
    
    // Setters
    void set_x(double x);
    void set_y(double y);
    void set_velocity_x(double velocity_x);
    void set_velocity_y(double velocity_y);
    void set_radius(double radius);
    
    // Movement logic
    void move();
};

#endif // BALL_H