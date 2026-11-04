#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y, float gap) 
    : x_(x), y_(y), gap_(gap), speed_(2.0f) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left at a constant speed
    x_ -= speed_;
}

// Generate method implementation
void Pipe::generate(float x, float y, float gap) {
    x_ = x;
    y_ = y;
    gap_ = gap;
}

// Get x position getter
float Pipe::getX() const {
    return x_;
}

// Get y position getter
float Pipe::getY() const {
    return y_;
}

// Get gap getter
float Pipe::getGap() const {
    return gap_;
}

// Get speed getter
float Pipe::getSpeed() const {
    return speed_;
}