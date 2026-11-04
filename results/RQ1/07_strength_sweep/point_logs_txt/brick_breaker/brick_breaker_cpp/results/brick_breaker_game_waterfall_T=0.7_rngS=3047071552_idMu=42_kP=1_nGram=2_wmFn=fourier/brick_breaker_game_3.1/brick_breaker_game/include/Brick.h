#ifndef BRICK_H
#define BRICK_H

#include <cstdint>

class Brick {
private:
    int32_t x_;
    int32_t y_;
    int32_t width_;
    int32_t height_;
    bool destroyed_;

public:
    explicit Brick(int32_t x = 0, int32_t y = 0, int32_t width = 50, int32_t height = 20);
    
    void destroy();
    void setPosition(int32_t x, int32_t y);
    
    int32_t getX() const;
    int32_t getY() const;
    int32_t getWidth() const;
    int32_t getHeight() const;
    bool isDestroyed() const;
};

#endif // BRICK_H