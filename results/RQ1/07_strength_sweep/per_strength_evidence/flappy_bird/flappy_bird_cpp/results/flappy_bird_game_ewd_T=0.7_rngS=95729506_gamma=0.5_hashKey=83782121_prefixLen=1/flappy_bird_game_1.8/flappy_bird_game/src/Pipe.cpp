#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(double x, double y) : x_(x), y_(y) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation - moves the pipe to the left
void Pipe::move() {
    x_ -= kSpeed_;
}

// Generate method implementation - resets pipe position
void Pipe::generate(double x, double y) {
    x_ = x;
    y_ = y;
}

// Get x position method implementation
double Pipe::getX() const {
    return x_;
}

// Get y position method implementation
double Pipe::getY() const {
    return y_;
}