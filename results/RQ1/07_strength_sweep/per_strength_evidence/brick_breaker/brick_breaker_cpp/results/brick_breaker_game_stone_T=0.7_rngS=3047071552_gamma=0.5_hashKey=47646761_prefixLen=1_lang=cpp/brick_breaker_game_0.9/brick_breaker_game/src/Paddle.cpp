#include "Paddle.h"

// Constructor implementation
Paddle::Paddle(float x, float y, float width, float height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height) {}

// Get the current X position
float Paddle::getX() const {
    return x_;
}

// Get the current Y position
float Paddle::getY() const {
    return y_;
}

// Get the paddle width
float Paddle::getWidth() const {
    return width_;
}

// Get the paddle height
float Paddle::getHeight() const {
    return height_;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle horizontally
void Paddle::move(float dx) {
    x_ += dx;
}