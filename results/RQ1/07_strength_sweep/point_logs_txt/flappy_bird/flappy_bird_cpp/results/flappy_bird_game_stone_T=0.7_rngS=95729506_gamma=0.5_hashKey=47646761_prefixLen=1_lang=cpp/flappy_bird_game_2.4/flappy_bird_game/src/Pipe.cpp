#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position(0), y_position(0) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe leftward (decrease x position)
    x_position -= 1;
}

// Generate method implementation
void Pipe::generate() {
    // In a real implementation, this would generate a new pipe at a random y position
    // For this simplified version, we'll just reset to initial position
    x_position = 0;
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

// Get pipe width method implementation
int Pipe::get_width() {
    return PIPE_WIDTH;
}

// Get pipe gap method implementation
int Pipe::get_gap() {
    return PIPE_GAP;
}