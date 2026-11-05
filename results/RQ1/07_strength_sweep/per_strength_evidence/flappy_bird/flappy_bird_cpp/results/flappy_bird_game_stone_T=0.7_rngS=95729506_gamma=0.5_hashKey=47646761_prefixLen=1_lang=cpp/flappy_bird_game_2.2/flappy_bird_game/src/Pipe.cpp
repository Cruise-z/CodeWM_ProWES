#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position_(0), y_position_(0) {}

// Move method implementation
void Pipe::move() {
    // In a real implementation, this would move the pipe to the left
    // For this simplified version, we'll just decrement the x position
    x_position_ -= 1;
}

// Generate method implementation
void Pipe::generate() {
    // In a real implementation, this would generate a new pipe at a random y position
    // For this simplified version, we'll just reset the y position
    y_position_ = 0;
}

// Get x position method implementation
int Pipe::get_x_position() const {
    return x_position_;
}

// Get y position method implementation
int Pipe::get_y_position() const {
    return y_position_;
}