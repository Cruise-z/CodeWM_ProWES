#include "Paddle.h"

Paddle::Paddle()
    : x_(360.0f),      // Default center position
      y_(550.0f),
      width_(80.0f),    // Default paddle dimensions
      height_(10.0f),
      speed_(5.0f) {}   // Default movement speed

Paddle::~Paddle() = default;

bool Paddle::moveUp() {
    // Move paddle up by its speed
    y_ -= speed_;
    
    // Return success (movement always succeeds for now)
    return true;
}

bool Paddle::moveDown() {
    // Move paddle down by its speed
    y_ += speed_;
    
    // Return success (movement always succeeds for now)
    return true;
}

float Paddle::getX() const {
    return x_;
}

float Paddle::getY() const {
    return y_;
}

float Paddle::getWidth() const {
    return width_;
}

float Paddle::getHeight() const {
    return height_;
}

void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Paddle::setSpeed(float speed) {
    speed_ = speed;
}