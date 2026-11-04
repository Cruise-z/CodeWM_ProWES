#include "Pipe.h"

// Constructor implementation with default values
Pipe::Pipe(float x, float y, float width, float gap, float speed) 
    : x_(x), y_(y), width_(width), gap_(gap), speed_(speed) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe leftward by subtracting speed from x position
    x_ -= speed_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    // Reset pipe position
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

// Get speed getter
float Pipe::getSpeed() const {
    return speed_;
}