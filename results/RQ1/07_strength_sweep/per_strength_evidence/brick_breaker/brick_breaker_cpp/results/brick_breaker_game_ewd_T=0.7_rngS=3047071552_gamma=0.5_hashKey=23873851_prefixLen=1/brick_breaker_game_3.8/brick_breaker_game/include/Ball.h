#ifndef BALL_H
#define BALL_H

class Ball {
public:
    // Constructor with default values
    explicit Ball(int x = 400, int y = 300, int dx = 2, int dy = -2);
    
    // Move the ball according to its velocity
    void move();
    
    // Getters for ball position
    int get_x() const;
    int get_y() const;
    
    // Getters for ball velocity
    int get_dx() const;
    int get_dy() const;
    
    // Setters for ball velocity
    void set_dx(int dx);
    void set_dy(int dy);

private:
    int x_;   // x coordinate of the ball
    int y_;   // y coordinate of the ball
    int dx_;  // x velocity of the ball
    int dy_;  // y velocity of the ball
};

#endif // BALL_H