#ifndef BALL_H
#define BALL_H

class Ball {
public:
    Ball();
    ~Ball();
    
    void move();
    
    // Getters for position
    float getX() const;
    float getY() const;
    
    // Setters for position
    void setX(float x);
    void setY(float y);
    
    // Getters for velocity
    float getVelocityX() const;
    float getVelocityY() const;
    
    // Setters for velocity
    void setVelocityX(float vx);
    void setVelocityY(float vy);

private:
    float x_;
    float y_;
    float velocity_x_;
    float velocity_y_;
};

#endif // BALL_H