#include "Paddle.h"

// Move the paddle according to its current velocity
void Paddle::move() {
    x_ += vx_;
}

// Get the current x position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Set the x position of the paddle
void Paddle::setX(float x) {
    x_ = x;
}

// Set the y position of the paddle
void Paddle::setY(float y) {
    y_ = y;
}

// Get the width of the paddle
float Paddle::getWidth() const {
    return width_;
}

// Get the height of the paddle
float Paddle::getHeight() const {
    return height_;
}

// Set the width of the paddle
void Paddle::setWidth(float width) {
    width_ = width;
}

// Set the height of the paddle
void Paddle::setHeight(float height) {
    height_ = height;
}

// Get the horizontal velocity of the paddle
float Paddle::getVelocityX() const {
    return vx_;
}

// Set the horizontal velocity of the paddle
void Paddle::setVelocityX(float vx) {
    vx_ = vx;
}