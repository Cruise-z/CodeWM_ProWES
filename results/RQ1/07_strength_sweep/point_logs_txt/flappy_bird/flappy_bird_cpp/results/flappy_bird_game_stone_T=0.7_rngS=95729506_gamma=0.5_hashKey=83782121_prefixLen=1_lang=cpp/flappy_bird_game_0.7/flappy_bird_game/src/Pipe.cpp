#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), 
      y_(y),
      width_(50.0f),
      gap_(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left by subtracting the speed
    x_ -= kSpeed_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    // Reset the pipe's position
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