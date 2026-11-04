#include "Brick.h"

Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(0.0f), 
      height_(0.0f), 
      is_destroyed_(false) {}

float Brick::getX() const {
    return x_;
}

float Brick::getY() const {
    return y_;
}

float Brick::getWidth() const {
    return width_;
}

float Brick::getHeight() const {
    return height_;
}

bool Brick::getIsDestroyed() const {
    return is_destroyed_;
}

void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

void Brick::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

void Brick::destroy() {
    is_destroyed_ = true;
}

bool Brick::isColliding(const Brick& other) const {
    // Simple axis-aligned bounding box collision detection
    return (x_ < other.x_ + other.width_ &&
            x_ + width_ > other.x_ &&
            y_ < other.y_ + other.height_ &&
            y_ + height_ > other.y_);
}