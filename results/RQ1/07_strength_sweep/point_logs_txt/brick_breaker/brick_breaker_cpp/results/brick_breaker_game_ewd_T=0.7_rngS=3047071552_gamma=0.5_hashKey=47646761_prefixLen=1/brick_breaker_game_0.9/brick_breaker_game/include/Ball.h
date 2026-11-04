#ifndef BALL_H
#define BALL_H

class Ball {
private:
    int x_;
    int y_;
    int dx_;
    int dy_;
    int radius_;

public:
    // Constructor with default values
    explicit Ball(int x = 0, int y = 0, int dx = 5, int dy = 5, int radius = 10);
    
    // Getters
    int x() const;
    int y() const;
    int dx() const;
    int dy() const;
    int radius() const;
    
    // Setters
    void set_x(int x);
    void set_y(int y);
    void set_dx(int dx);
    void set_dy(int dy);
    void set_radius(int radius);
    
    // Move the ball by its velocity
    void move();
    
    // Reverse the horizontal direction
    void reverse_horizontal_direction();
    
    // Reverse the vertical direction
    void reverse_vertical_direction();
};

#endif // BALL_H