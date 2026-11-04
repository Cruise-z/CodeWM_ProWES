#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(double x, double y, double gap) 
    : x_(x), y_(y), gap_(gap) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation - decreases x position to move left
void Pipe::move() {
    x_ -= 5.0;  // Move left by 5 units per frame
}

// Generate method implementation - resets pipe position and parameters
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