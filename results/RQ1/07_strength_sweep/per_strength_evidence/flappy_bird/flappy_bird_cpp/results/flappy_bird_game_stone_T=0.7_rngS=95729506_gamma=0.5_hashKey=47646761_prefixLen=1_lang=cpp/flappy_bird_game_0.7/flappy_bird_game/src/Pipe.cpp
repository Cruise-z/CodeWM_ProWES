#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : position_(0) {}

// Move action increases pipe's position
void Pipe::move() {
    position_++;
}

// Generate action resets pipe's position
void Pipe::generate() {
    position_ = 0;
}

// Get current pipe position
int Pipe::get_position() const {
    return position_;
}