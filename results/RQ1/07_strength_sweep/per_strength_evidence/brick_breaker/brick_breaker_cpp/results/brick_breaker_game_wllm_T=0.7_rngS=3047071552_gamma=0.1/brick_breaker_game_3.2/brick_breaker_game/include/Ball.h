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
    Ball(float x = 0.0f, float y = 0.0f, float radius = 5.0f);
    
    void move();
    void changeDirectionX();
    void changeDirectionY();
    
    // Getters
    float getX() const;
    float getY() const;
    float getRadius() const;
    float getVelocityX() const;
    float getVelocityY() const;
    
    // Setters
    void setX(float x);
    void setY(float y);
    void setVelocityX(float vx);
    void setVelocityY(float vy);
};

#endif // BALL_H