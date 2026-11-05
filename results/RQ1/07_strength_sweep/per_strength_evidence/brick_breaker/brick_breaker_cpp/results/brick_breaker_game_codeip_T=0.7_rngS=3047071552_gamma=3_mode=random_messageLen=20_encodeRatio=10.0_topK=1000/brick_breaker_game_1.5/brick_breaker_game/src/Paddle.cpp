#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() 
    : x_(0.0f), y_(0.0f), width_(0.0f), height_(0.0f), speed_(0.0f) {}

// Move the paddle to the left
void Paddle::moveLeft() {
    x_ -= speed_;
}

// Move the paddle to the right
void Paddle::moveRight() {
    x_ += speed_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the size of the paddle
void Paddle::setSize(float width, float height) {
    width_ = width;
    height_ = height;
}

// Set the speed of the paddle
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

// Get the current x position
float Paddle::getX() const {
    return x_;
}

// Get the current y position
float Paddle::getY() const {
    return y_;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}

// Get the speed of the paddle
float Paddle::getSpeed() const {
    return speed_;
}