#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position(0), y_position(0) {}

// Move method implementation
void Pipe::move() {
    // In a real implementation, this would move the pipe to the left
    // For this simple example, we'll just decrease the x position
    x_position -= 1;
}

// Generate method implementation
void Pipe::generate() {
    // In a real implementation, this would generate a new pipe at a random y position
    // For this simple example, we'll just reset the y position to 0
    y_position = 0;
}

// Get x position method implementation
int Pipe::get_x_position() const {
    return x_position;
}

// Get y position method implementation
int Pipe::get_y_position() const {
    return y_position;
}