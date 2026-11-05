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
    // Constructor with default values
    explicit Ball(float x = 400.0f, float y = 300.0f, float radius = 10.0f);
    
    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;
    
    // Setters
    void setPosition(float x, float y);
    void setVelocity(float vx, float vy);
    
    // Movement
    void move();
    
    // Reset ball to center
    void reset();
};

#endif // BALL_H