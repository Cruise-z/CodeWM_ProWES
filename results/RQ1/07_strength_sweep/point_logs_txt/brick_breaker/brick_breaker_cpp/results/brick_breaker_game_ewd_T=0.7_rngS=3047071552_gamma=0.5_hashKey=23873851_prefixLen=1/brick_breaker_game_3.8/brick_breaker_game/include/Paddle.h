#ifndef PADDLE_H
#define PADDLE_H

class Paddle {
public:
    // Constructor with default values
    explicit Paddle(int x = 350, int y = 550, int width = 100);
    
    // Move the paddle left
    void move_left();
    
    // Move the paddle right
    void move_right();
    
    // Getters for paddle position
    int get_x() const;
    int get_y() const;
    int get_width() const;
    
    // Check if paddle is at left edge
    bool is_at_left_edge() const;
    
    // Check if paddle is at right edge
    bool is_at_right_edge() const;

private:
    int x_;      // x coordinate of the paddle
    int y_;      // y coordinate of the paddle
    int width_;  // width of the paddle
    static const int kSpeed;     // Speed of paddle movement
    static const int kBoundary;  // Boundary limit for paddle movement
};

#endif // PADDLE_H