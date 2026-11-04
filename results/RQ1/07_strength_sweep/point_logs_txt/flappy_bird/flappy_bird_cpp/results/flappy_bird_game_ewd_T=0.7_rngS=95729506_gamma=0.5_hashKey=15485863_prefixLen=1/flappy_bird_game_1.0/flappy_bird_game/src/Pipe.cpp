#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y, float width, float gap) 
    : x_(x), y_(y), width_(width), gap_(gap) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left at a constant speed
    x_ -= SPEED_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    // Reset the pipe's position
    x_ = x;
    y_ = y;
}

// Get X coordinate
float Pipe::getX() const {
    return x_;
}

// Get Y coordinate
float Pipe::getY() const {
    return y_;
}

// Get width
float Pipe::getWidth() const {
    return width_;
}

// Get gap
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    // Assume pipe is off screen if it moves completely off the left side of the screen
    return x_ + width_ < 0;
}