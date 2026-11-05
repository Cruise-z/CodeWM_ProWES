#ifndef BALL_H
#define BALL_H

class Ball {
public:
    Ball() = default;
    virtual ~Ball() = default;
    
    // Move the ball according to its current velocity
    virtual void move();
    
    // Get the current x position of the ball
    virtual float getX() const;
    
    // Get the current y position of the ball
    virtual float getY() const;
    
    // Set the x position of the ball
    virtual void setX(float x);
    
    // Set the y position of the ball
    virtual void setY(float y);
    
    // Get the horizontal velocity of the ball
    virtual float getVelocityX() const;
    
    // Get the vertical velocity of the ball
    virtual float getVelocityY() const;
    
    // Set the horizontal velocity of the ball
    virtual void setVelocityX(float vx);
    
    // Set the vertical velocity of the ball
    virtual void setVelocityY(float vy);

private:
    float x_ = 0.0f;     // x position
    float y_ = 0.0f;     // y position
    float vx_ = 2.0f;    // horizontal velocity
    float vy_ = 2.0f;    // vertical velocity
};

#endif // BALL_H