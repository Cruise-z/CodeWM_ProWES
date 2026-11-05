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
    float getX() const;
    float getY() const;
    void setDirection(float dx, float dy);
};

#endif // BALL_H