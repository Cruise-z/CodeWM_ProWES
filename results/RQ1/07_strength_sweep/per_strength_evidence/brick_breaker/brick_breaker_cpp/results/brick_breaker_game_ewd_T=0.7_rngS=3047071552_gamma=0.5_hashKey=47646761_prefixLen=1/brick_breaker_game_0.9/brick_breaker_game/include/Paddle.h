#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
private:
    int x_;
    int y_;
    int width_;
    int height_;
    int speed_;

public:
    // Constructor with default values
    explicit Paddle(int x = 0, int y = 0, int width = 100, int height = 20, int speed = 10);
    
    // Getters
    int x() const;
    int y() const;
    int width() const;
    int height() const;
    int speed() const;
    
    // Setters
    void set_x(int x);
    void set_y(int y);
    void set_width(int width);
    void set_height(int height);
    void set_speed(int speed);
    
    // Move the paddle left
    void move_left();
    
    // Move the paddle right
    void move_right();
    
    // Check if a point is inside the paddle
    bool contains(int x, int y) const;
};

#endif // PADDLE_H