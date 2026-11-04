#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) : x_(x), y_(y) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= kSpeed_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get x position method implementation
float Pipe::getX() const {
    return x_;
}

// Get y position method implementation
float Pipe::getY() const {
    return y_;
}