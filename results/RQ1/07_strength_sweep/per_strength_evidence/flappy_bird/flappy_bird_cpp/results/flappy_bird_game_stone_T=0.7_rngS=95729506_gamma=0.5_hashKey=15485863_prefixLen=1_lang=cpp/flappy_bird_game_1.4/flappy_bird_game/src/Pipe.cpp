#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left by the speed
    x_ -= kSpeed_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    // Reset the pipe position
    x_ = x;
    y_ = y;
}

// GetX method implementation
float Pipe::GetX() const {
    return x_;
}

// GetY method implementation
float Pipe::GetY() const {
    return y_;
}

// GetWidth method implementation
float Pipe::GetWidth() const {
    return width_;
}

// GetGap method implementation
float Pipe::GetGap() const {
    return gap_;
}