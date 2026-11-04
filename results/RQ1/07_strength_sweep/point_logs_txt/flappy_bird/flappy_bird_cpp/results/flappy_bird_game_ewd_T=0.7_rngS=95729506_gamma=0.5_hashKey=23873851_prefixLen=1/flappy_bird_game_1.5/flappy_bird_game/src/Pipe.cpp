#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),
      gap_(150.0f) {}

// Move method implementation - moves the pipe to the left
void Pipe::move() {
    x_ -= SPEED_;
}

// Generate method implementation - resets pipe position and y value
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
    return x_ + width_ < 0;
}