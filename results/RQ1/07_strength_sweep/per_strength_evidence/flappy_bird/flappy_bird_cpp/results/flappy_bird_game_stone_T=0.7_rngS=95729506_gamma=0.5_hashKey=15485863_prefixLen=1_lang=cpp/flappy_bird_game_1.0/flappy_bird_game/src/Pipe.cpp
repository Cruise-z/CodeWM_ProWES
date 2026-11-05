#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y, float width, float gap, float speed) 
    : x_(x), y_(y), width_(width), gap_(gap), speed_(speed) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left by its speed
    x_ -= speed_;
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

// Get speed
float Pipe::getSpeed() const {
    return speed_;
}