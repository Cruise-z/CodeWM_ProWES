#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position_(kDefaultXPosition), y_position_(kDefaultYPosition) {}

// Move method implementation
void Pipe::move() {
    x_position_ -= 1;  // Pipe moves leftward
}

// Generate method implementation
void Pipe::generate() {
    // In a more complex implementation, this might generate new pipes
    // For now, we'll just reset to default position
    x_position_ = kDefaultXPosition;
    y_position_ = kDefaultYPosition;
}

// Get x position method implementation
int Pipe::get_x_position() const {
    return x_position_;
}

// Get y position method implementation
int Pipe::get_y_position() const {
    return y_position_;
}