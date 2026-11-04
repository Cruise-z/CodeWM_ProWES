#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    double x_;
    double y_;
    double width_;
    double height_;
    double velocity_;

public:
    // Constructor with default values
    explicit Paddle(double x = 0.0, double y = 0.0, double width = 10.0, double height = 50.0);
    
    // Move the paddle based on its velocity
    void move();
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_width() const;
    double get_height() const;
    
    // Setters
    void set_position(double x, double y);
    void set_velocity(double velocity);
    void set_size(double width, double height);
    
    // Reset paddle to initial state
    void reset();
};

#endif // PADDLE_H