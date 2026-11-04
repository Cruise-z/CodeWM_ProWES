#ifndef BALL_H
#define BALL_H

class Ball {
public:
    // Constructor with default values
    Ball(int x = 0, int y = 0, int dx = 5, int dy = 5);
    
    // Destructor
    ~Ball() = default;
    
    // Move the ball according to its velocity
    void move();
    
    // Getters for ball position
    int getX() const;
    int getY() const;
    
    // Getters for ball velocity
    int getDx() const;
    int getDy() const;
    
    // Setters for ball position
    void setX(int x);
    void setY(int y);
    
    // Setters for ball velocity
    void setDx(int dx);
    void setDy(int dy);

private:
    int x_;   // X coordinate of the ball
    int y_;   // Y coordinate of the ball
    int dx_;  // Velocity in X direction
    int dy_;  // Velocity in Y direction
};

#endif // BALL_H