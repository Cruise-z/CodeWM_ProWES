#ifndef BALL_H
#define BALL_H

#include <cstdint>

class Ball {
private:
    int32_t x_;
    int32_t y_;
    int32_t dx_;
    int32_t dy_;
    uint32_t radius_;

public:
    explicit Ball(int32_t x = 0, int32_t y = 0, int32_t dx = 0, int32_t dy = 0, uint32_t radius = 10);
    
    void move();
    void setPosition(int32_t x, int32_t y);
    void setVelocity(int32_t dx, int32_t dy);
    void reverseX();
    void reverseY();
    
    int32_t getX() const;
    int32_t getY() const;
    int32_t getDx() const;
    int32_t getDy() const;
    uint32_t getRadius() const;
};

#endif // BALL_H