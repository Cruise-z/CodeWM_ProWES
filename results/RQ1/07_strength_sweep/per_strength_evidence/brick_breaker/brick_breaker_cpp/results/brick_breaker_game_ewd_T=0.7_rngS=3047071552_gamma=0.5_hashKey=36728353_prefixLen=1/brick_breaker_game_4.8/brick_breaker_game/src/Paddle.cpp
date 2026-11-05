#include "Paddle.h"

// Constructor with default position
Paddle::Paddle()
    : x_(350.0f)
    , y_(550.0f)
    , width_(100.0f)
    , height_(20.0f) {}

// Move the paddle left
void Paddle::moveLeft() {
    x_ -= 10.0f;
}

// Move the paddle right
void Paddle::moveRight() {
    x_ += 10.0f;
}

// Get the current x position of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current y position of the paddle
float Paddle::getY() const {
    return y_;
}

// Set the position of the paddle
void Paddle::setPosition(float x, float y) {
    x_ = x;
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