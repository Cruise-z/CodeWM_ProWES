#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;
    float radius_;

public:
    Ball(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f, float radius = 10.0f);
    
    void move();
    void setPosition(float x, float y);
    void setVelocity(float dx, float dy);
    float getX() const;
    float getY() const;
    float getRadius() const;
    void reverseXDirection();
    void reverseYDirection();
};

#endif // BALL_H