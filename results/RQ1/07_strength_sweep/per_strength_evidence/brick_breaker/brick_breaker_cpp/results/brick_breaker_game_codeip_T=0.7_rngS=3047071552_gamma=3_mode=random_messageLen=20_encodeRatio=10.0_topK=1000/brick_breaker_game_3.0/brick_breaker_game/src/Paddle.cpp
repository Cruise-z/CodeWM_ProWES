#include "Paddle.h"
#include <algorithm>

// Default constructor initializes paddle at default position
Paddle::Paddle()
    : x_(0.0f),
      y_(0.0f),
      width_(10.0f),
      height_(50.0f) {}

// Destructor
Paddle::~Paddle() = default;

// Move the paddle based on input direction
std::string Paddle::move(int direction) {
    // Simple movement logic - in a real implementation,
    // this would be constrained by game boundaries
    if (direction == -1) {
        // Move left
        x_ -= 5.0f;
    } else if (direction == 1) {
        // Move right
        x_ += 5.0f;
    }
    // If direction is 0, no movement
    
    return "Paddle moved successfully";
}

// Get the current x position of the paddle
float Paddle::get_x() const {
    return x_;
}

// Get the current y position of the paddle
float Paddle::get_y() const {
    return y_;
}

// Set the x position of the paddle
void Paddle::set_x(float x) {
    x_ = x;
}

// Set the y position of the paddle
void Paddle::set_y(float y) {
    y_ = y;
}

// Get the width of the paddle
float Paddle::get_width() const {
    return width_;
}

// Get the height of the paddle
float Paddle::get_height() const {
    return height_;
}