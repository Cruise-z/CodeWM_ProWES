#include "Pipe.h"

Pipe::Pipe() : x_position_(800.0), y_position_(0.0), width_(50.0), height_(300.0) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move the pipe to the left
    x_position_ -= 2.0;  // Adjust this value to control pipe speed
}

void Pipe::generate() {
    // Reset pipe position to the right side of the screen
    x_position_ = 800.0;
    
    // Generate a random height for the top pipe
    // This is a simple implementation - in a real game, you'd want more sophisticated generation
    height_ = 100.0 + static_cast<double>(rand() % 200);  // Random height between 100 and 300
    
    // Set the y_position_ to create a gap for the bird to pass through
    // Assuming a constant gap size of 150 units
    y_position_ = height_ + 150.0;
}