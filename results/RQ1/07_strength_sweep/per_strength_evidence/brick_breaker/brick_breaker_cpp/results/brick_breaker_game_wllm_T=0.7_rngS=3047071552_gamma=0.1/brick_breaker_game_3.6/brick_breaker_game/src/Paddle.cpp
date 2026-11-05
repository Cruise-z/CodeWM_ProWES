#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height, float speed)
    : x_(x), y_(y), width_(width), height_(height), speed_(speed) {}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= speed_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += speed_;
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

// Get the speed of the paddle
float Paddle::getSpeed() const {
    return speed_;
}

// Set the x position of the paddle
void Paddle::setX(float x) {
    x_ = x;
}

// Set the y position of the paddle
void Paddle::setY(float y) {
    y_ = y;
}