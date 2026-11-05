#include "Paddle.h"

// Constructor implementation
Paddle::Paddle() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(100.0f), 
      height_(20.0f) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Get the current x-coordinate of the paddle
float Paddle::getX() const {
    return x_;
}

// Get the current y-coordinate of the paddle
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

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Move the paddle horizontally
void Paddle::moveHorizontal(float delta_x) {
    x_ += delta_x;
}

// Move the paddle vertically
void Paddle::moveVertical(float delta_y) {
    y_ += delta_y;
}