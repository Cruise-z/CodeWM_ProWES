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
    void updatePosition(float newX, float newY);
    void updateVelocity(float newDx, float newDy);
    
    float getX() const;
    float getY() const;
    float getDx() const;
    float getDy() const;
    float getRadius() const;
};

#endif // BALL_H