#include "Paddle.h"

// Define static constants
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kDefaultSpeed = 8.0f;

// Constructor implementation
Paddle::Paddle() 
    : x_(350.0f),           // Center of screen (assuming 800px width)
      y_(500.0f),           // Near bottom of screen (assuming 600px height)
      width_(kDefaultWidth),
      height_(kDefaultHeight) {
}

// Destructor implementation
Paddle::~Paddle() = default;

// Move the paddle up
void Paddle::moveUp() {
    y_ -= kDefaultSpeed;
}

// Move the paddle down
void Paddle::moveDown() {
    y_ += kDefaultSpeed;
}

// Get the paddle's current x position
float Paddle::getX() const {
    return x_;
}

// Get the paddle's current y position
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