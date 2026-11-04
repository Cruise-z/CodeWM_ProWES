#ifndef BALL_H
#define BALL_H

#include <utility>

class Ball {
private:
    std::pair<float, float> position;
    std::pair<float, float> velocity;
    float radius;

public:
    Ball(float x = 0.0f, float y = 0.0f, float velX = 1.0f, float velY = 1.0f);
    
    void move();
    void setPosition(float x, float y);
    void setVelocity(float vx, float vy);
    std::pair<float, float> getPosition() const;
    std::pair<float, float> getVelocity() const;
    float getRadius() const;
};

#endif // BALL_H