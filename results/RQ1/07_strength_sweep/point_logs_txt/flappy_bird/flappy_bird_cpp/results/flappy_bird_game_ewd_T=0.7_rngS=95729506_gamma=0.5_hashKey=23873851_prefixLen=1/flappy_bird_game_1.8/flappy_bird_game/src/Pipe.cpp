#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),
      height_(300.0f) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation - moves the pipe leftward
void Pipe::move() {
    x_ -= 2.0f;  // Move pipe leftward at a constant speed
}

// Generate method implementation - resets pipe position
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// GetX method implementation - returns current x position
float Pipe::GetX() const {
    return x_;
}

// GetY method implementation - returns current y position
float Pipe::GetY() const {
    return y_;
}