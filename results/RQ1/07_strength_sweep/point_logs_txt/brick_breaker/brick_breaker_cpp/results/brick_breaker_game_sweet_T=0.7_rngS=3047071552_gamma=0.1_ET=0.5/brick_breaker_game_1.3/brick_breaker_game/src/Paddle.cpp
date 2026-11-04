#include "Paddle.h"

// Define static constants
const float Paddle::kDefaultWidth = 100.0f;
const float Paddle::kDefaultHeight = 20.0f;
const float Paddle::kDefaultSpeed = 300.0f;

// Constructor implementation
Paddle::Paddle() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(kDefaultWidth), 
      height_(kDefaultHeight),
      kDefaultWidth(kDefaultWidth),
      kDefaultHeight(kDefaultHeight),
      kDefaultSpeed(kDefaultSpeed) {
    // Initialize paddle at center of screen
    x_ = 400.0f;  // Assuming screen width of 800px
    y_ = 500.0f;  // Assuming screen height of 600px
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