#ifndef BALL_H
#define BALL_H

class Ball {
private:
    float x_;
    float y_;
    float dx_;
    float dy_;

public:
    Ball();
    ~Ball() = default;
    
    void move();
    void setPosition(float x, float y);
    void setVelocity(float dx, float dy);
    float getX() const;
    float getY() const;
    float getDX() const;
    float getDY() const;
};

#endif // BALL_H