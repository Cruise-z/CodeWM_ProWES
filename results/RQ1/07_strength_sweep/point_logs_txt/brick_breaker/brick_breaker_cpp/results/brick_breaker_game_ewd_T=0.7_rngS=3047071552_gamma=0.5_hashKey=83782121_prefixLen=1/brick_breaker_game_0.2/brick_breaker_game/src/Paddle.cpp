#include "Paddle.h"

// Default constructor
Paddle::Paddle() 
    : x_(350.0f), 
      y_(550.0f), 
      width_(100.0f), 
      height_(20.0f), 
      speed_(5.0f) {}

// Constructor with custom properties
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height), 
      speed_(speed) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += speed_;
}

// Get the current X position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current Y position of the paddle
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

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the paddle's width
void Paddle::setWidth(float width) {
    width_ = width;
}

// Set the paddle's height
void Paddle::setHeight(float height) {
    height_ = height;
}

// Set the paddle's speed
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}