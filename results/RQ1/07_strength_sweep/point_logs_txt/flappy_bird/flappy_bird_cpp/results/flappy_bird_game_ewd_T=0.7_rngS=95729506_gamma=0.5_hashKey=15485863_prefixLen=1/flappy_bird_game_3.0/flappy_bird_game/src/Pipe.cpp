#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(int x, int y) : x_(x), y_(y) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= kSpeed;
}

// Generate method implementation
void Pipe::generate(int x, int y) {
    x_ = x;
    y_ = y;
}

// GetX method implementation
int Pipe::GetX() const {
    return x_;
}

// GetY method implementation
int Pipe::GetY() const {
    return y_;
}