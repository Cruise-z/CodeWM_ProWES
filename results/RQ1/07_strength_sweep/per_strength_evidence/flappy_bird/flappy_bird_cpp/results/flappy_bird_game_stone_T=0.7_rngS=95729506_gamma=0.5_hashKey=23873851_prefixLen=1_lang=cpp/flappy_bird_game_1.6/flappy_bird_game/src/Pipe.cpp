#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(double x, double y, double gap) 
    : x_(x), y_(y), gap_(gap) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= kSpeed_;
}

// Generate method implementation
void Pipe::generate(double x, double y, double gap) {
    x_ = x;
    y_ = y;
    gap_ = gap;
}

// Get x position method implementation
double Pipe::getX() const {
    return x_;
}

// Get y position method implementation
double Pipe::getY() const {
    return y_;
}

// Get gap method implementation
double Pipe::getGap() const {
    return gap_;
}