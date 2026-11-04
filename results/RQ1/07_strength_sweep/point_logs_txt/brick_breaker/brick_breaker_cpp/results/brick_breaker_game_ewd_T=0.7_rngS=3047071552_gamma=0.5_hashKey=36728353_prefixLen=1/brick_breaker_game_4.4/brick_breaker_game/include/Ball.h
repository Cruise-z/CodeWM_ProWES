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
    void reset();
    
    // Getters
    float getX() const;
    float getY() const;
    float getDx() const;
    float getDy() const;
    float getSpeed() const;
    
    // Setters
    void setX(float x);
    void setY(float y);
    void setDx(float dx);
    void setDy(float dy);
    void setSpeed(float speed);
};

#endif // BALL_H