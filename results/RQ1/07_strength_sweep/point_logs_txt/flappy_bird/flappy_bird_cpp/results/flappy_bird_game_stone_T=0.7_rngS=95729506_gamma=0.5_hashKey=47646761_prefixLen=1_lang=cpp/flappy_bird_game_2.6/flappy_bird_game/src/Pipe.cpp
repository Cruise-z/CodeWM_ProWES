#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_(500.0), top_height_(100.0), bottom_height_(100.0), passed_(false) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move the pipe horizontally to the left
void Pipe::move() {
    x_ -= 2.0;  // Move pipe leftward
}

// Generate a new pipe at random heights
void Pipe::generate() {
    // Reset pipe position to the right edge
    x_ = 500.0;
    
    // Generate random heights for top and bottom pipes
    // Assuming screen height is 600 pixels, and we need space for the bird
    top_height_ = 100.0 + (rand() % 300);  // Random height between 100 and 400
    bottom_height_ = 600.0 - top_height_ - 150.0;  // Leave 150px gap between pipes
    
    // Mark as not yet passed
    passed_ = false;
}