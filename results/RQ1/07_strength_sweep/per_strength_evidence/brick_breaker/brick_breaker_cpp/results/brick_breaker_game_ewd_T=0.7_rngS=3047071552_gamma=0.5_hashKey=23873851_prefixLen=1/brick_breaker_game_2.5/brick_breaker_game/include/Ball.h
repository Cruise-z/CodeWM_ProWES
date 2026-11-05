#ifndef BALL_H
#define BALL_H

class Ball {
public:
    // Constructor with default values
    Ball(float x = 0.0f, float y = 0.0f, float dx = 1.0f, float dy = 1.0f);
    
    // Destructor
    ~Ball() = default;
    
    // Move the ball based on its velocity
    void move();
    
    // Getters for ball position
    float getX() const;
    float getY() const;
    
    // Getters for ball velocity
    float getDX() const;
    float getDY() const;
    
    // Setters for ball position
    void setX(float x);
    void setY(float y);
    
    // Setters for ball velocity
    void setDX(float dx);
    void setDY(float dy);

private:
    float x_;   // X coordinate of the ball
    float y_;   // Y coordinate of the ball
    float dx_;  // X velocity of the ball
    float dy_;  // Y velocity of the ball
};

#endif // BALL_H