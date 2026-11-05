#include "Paddle.h"

// Default constructor
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(60.0f), height_(10.0f), speed_(5.0f) {}

// Parameterized constructor
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Getters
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

float Paddle::getSpeed() const {
    return speed_;
}

// Setters
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
}

// Check if the paddle collides with the given coordinates
bool Paddle::collidesWith(float x, float y) const {
    return (x >= x_ && x <= x_ + width_ && 
            y >= y_ && y <= y_ + height_);
}