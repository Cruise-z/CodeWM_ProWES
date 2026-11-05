#include "Paddle.h"

// Default values initialization
const float Paddle::kDefaultX = 400.0f;
const float Paddle::kDefaultY = 550.0f;
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;

// Constructor implementation
Paddle::Paddle()
    : x_(kDefaultX),
      y_(kDefaultY),
      width_(kDefaultWidth),
      height_(kDefaultHeight) {}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle vertically
void Paddle::move(float dy) {
    y_ += dy;
}

// Set the paddle's position
void Paddle::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the paddle's current x-position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y-position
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

// Set the paddle's width
void Paddle::setWidth(float width) {
    width_ = width;
}

// Set the paddle's height
void Paddle::setHeight(float height) {
    height_ = height;
}