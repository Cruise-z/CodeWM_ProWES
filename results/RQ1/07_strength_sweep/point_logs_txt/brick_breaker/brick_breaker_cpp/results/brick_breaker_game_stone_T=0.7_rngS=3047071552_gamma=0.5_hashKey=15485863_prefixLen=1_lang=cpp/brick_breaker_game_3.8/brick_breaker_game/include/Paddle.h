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
    explicit Paddle(double x = 0.0, double y = 0.0, double width = 10.0, 
                    double height = 50.0, double velocity = 5.0);
    
    // Getters
    double get_x() const;
    double get_y() const;
    double get_width() const;
    double get_height() const;
    double get_velocity() const;
    
    // Setters
    void set_x(double x);
    void set_y(double y);
    void set_width(double width);
    void set_height(double height);
    void set_velocity(double velocity);
    
    // Movement logic
    void move_up();
    void move_down();
};

#endif // PADDLE_H