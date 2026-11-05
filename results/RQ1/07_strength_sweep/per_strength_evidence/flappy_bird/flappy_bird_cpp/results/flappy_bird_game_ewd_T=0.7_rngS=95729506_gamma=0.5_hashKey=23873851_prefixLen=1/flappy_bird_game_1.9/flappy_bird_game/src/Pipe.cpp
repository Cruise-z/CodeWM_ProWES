#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float height) : x_(x), height_(height) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= kSpeed;
}

// Generate method implementation
void Pipe::generate(float x, float height) {
    x_ = x;
    height_ = height;
}

// GetX method implementation
float Pipe::GetX() const {
    return x_;
}

// GetHeight method implementation
float Pipe::GetHeight() const {
    return height_;
}