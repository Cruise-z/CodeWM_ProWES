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

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the current x position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current y position of the paddle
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

// Set the speed of the paddle
void Paddle::setSpeed(float speed) {
    speed_ = speed;
}

// Get the speed of the paddle
float Paddle::getSpeed() const {
    return speed_;
}