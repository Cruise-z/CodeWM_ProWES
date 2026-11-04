#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(50.0f), 
      gap_(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe leftward at a constant speed
    x_ -= SPEED_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get x position getter
float Pipe::getX() const {
    return x_;
}

// Get y position getter
float Pipe::getY() const {
    return y_;
}

// Get width getter
float Pipe::getWidth() const {
    return width_;
}

// Get gap getter
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    // Assuming screen width is 800px and pipe width is 50px
    // Pipe is considered off screen when it's completely past the left edge
    return x_ + width_ < 0;
}