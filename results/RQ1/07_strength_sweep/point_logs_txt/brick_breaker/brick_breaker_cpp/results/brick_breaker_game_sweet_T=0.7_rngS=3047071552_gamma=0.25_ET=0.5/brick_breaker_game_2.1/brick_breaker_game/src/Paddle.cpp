#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), velocity_(5.0f) {}

// Move the paddle up
void Paddle::moveUp() {
    y_ -= velocity_;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += velocity_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Set the velocity of the paddle
void Paddle::setVelocity(float v) {
    velocity_ = v;
}

// Get the x-coordinate of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the y-coordinate of the paddle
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

// Get the velocity of the paddle
float Paddle::getVelocity() const {
    return velocity_;
}