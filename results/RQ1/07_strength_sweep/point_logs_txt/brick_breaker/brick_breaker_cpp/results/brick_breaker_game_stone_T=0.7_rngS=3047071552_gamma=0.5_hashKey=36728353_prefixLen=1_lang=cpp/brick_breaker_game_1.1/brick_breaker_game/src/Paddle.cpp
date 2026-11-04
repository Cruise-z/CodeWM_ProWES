#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += speed_;
}

// Update the paddle's position
void Paddle::updatePosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's x coordinate
float Paddle::getX() const {
    return x_;
}

// Get the paddle's y coordinate
float Paddle::getY() const {
    return y_;
}

// Get the paddle's width
float Paddle::getWidth() const {
    return width_;
}

// Get the paddle's height
float Paddle::getHeight() const {
    return height_;
}

// Get the paddle's speed
float Paddle::getSpeed() const {
    return speed_;
}