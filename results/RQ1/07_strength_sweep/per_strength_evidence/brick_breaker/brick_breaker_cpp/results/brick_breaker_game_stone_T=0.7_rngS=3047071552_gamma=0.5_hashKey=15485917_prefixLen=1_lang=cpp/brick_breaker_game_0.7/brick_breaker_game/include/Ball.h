#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;
    float speed_;

public:
    Ball(float x = 0.0f, float y = 0.0f, float dx = 1.0f, float dy = 1.0f, float speed = 5.0f);
    
    void move();
    void setPosition(float x, float y);
    void setVelocity(float dx, float dy);
    void reverseX();
    void reverseY();
    
    float getX() const;
    float getY() const;
    float getDX() const;
    float getDY() const;
    float getSpeed() const;
};

#endif // BALL_H