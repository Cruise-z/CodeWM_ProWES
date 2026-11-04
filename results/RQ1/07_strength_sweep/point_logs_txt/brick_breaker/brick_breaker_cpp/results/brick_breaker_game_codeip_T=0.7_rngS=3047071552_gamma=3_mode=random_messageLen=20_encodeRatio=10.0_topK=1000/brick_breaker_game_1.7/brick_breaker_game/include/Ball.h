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
    Ball(float x = 0.0f, float y = 0.0f, float dx = 1.0f, float dy = 1.0f, float radius = 5.0f);
    
    void move();
    void setPosition(float x, float y);
    void setDirection(float dx, float dy);
    float getX() const;
    float getY() const;
    float getDirectionX() const;
    float getDirectionY() const;
    float getRadius() const;
};

#endif // BALL_H