#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position_(0), y_position_(0) {}

// Move method implementation
void Pipe::move() {
    // Pipe moves left by decrementing its x position
    x_position_--;
}

// Generate method implementation
void Pipe::generate() {
    // In a real implementation, this would generate a new pipe at a random y position
    // For this simple test version, we'll just leave the position unchanged
    // or could implement a simple random generation if needed
}

// Get x position method implementation
int Pipe::get_x_position() const {
    return x_position_;
}

// Get y position method implementation
int Pipe::get_y_position() const {
    return y_position_;
}