#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left at a constant speed
    x_ -= kSpeed_;
}

// Get x position method implementation
float Pipe::getX() const {
    return x_;
}

// Get y position method implementation
float Pipe::getY() const {
    return y_;
}

// Get width method implementation
float Pipe::getWidth() const {
    return width_;
}

// Get gap method implementation
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen method implementation
bool Pipe::isOffScreen() const {
    // Assuming screen width is 800 pixels, pipe is off screen when it's completely past the left edge
    return x_ + width_ < 0;
}

// Reset pipe method implementation
void Pipe::reset(float new_x) {
    x_ = new_x;
}