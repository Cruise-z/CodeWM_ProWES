#ifndef BALL_H
#define BALL_H

class Ball {
public:
    // Constructor with default position and velocity
    Ball();
    
    // Move the ball based on its current velocity
    void move();
    
    // Get the current x position of the ball
    float getX() const;
    
    // Get the current y position of the ball
    float getY() const;
    
    // Set the position of the ball
    void setPosition(float x, float y);
    
    // Get the velocity in x direction
    float getVelocityX() const;
    
    // Get the velocity in y direction
    float getVelocityY() const;
    
    // Set the velocity in x direction
    void setVelocityX(float vx);
    
    // Set the velocity in y direction
    void setVelocityY(float vy);

private:
    float x_;       // Current x position
    float y_;       // Current y position
    float vx_;      // Velocity in x direction
    float vy_;      // Velocity in y direction
};

#endif // BALL_H