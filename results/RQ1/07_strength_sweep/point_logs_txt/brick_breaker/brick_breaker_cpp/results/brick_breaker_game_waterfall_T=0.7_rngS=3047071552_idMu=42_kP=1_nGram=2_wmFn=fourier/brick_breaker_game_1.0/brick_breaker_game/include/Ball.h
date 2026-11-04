#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float velocity_x_;
    float velocity_y_;
    float radius_;

public:
    Ball();
    ~Ball() = default;
    
    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;
    
    // Setters
    void setPosition(float x, float y);
    void setVelocity(float vx, float vy);
    void setRadius(float radius);
    
    // Movement
    void move();
};

#endif // BALL_H