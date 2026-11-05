#ifndef PADDLE_H
#define PADDLE_H

#include <cstdint>

class Paddle {
private:
    int32_t x_;
    int32_t y_;
    int32_t width_;
    int32_t height_;
    int32_t speed_;

public:
    explicit Paddle(int32_t x = 0, int32_t y = 0, int32_t width = 100, int32_t height = 20, int32_t speed = 5);
    
    void moveLeft();
    void moveRight();
    void setPosition(int32_t x, int32_t y);
    
    int32_t getX() const;
    int32_t getY() const;
    int32_t getWidth() const;
    int32_t getHeight() const;
    int32_t getSpeed() const;
};

#endif // PADDLE_H