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
    explicit Paddle(double x = 0.0, double y = 0.0, double width = 100.0, 
                    double height = 20.0, double velocity = 5.0);

    // Delete copy constructor and assignment operator to prevent copying
    Paddle(const Paddle&) = delete;
    Paddle& operator=(const Paddle&) = delete;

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

    // Move the paddle left
    void move_left();

    // Move the paddle right
    void move_right();

    // Reset the paddle to its initial position
    void reset();
};

#endif // PADDLE_H