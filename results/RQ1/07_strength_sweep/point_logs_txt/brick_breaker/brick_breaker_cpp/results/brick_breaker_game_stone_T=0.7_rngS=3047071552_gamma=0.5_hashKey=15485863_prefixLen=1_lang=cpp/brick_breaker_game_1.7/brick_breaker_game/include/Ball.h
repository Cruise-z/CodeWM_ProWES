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
                  double velocity_y = 0.0, double radius = 10.0);

    // Delete copy constructor and assignment operator to prevent copying
    Ball(const Ball&) = delete;
    Ball& operator=(const Ball&) = delete;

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

    // Move the ball based on its velocity
    void move();

    // Reverse the horizontal velocity
    void reverse_horizontal_velocity();

    // Reverse the vertical velocity
    void reverse_vertical_velocity();
};

#endif // BALL_H