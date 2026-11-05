#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_position(0.0f), 
      y_position(0.0f), 
      width(50.0f), 
      gap_size(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left at a constant speed
    x_position -= SPEED;
}

// Generate method implementation
void Pipe::generate() {
    // Reset pipe to starting position when it moves off screen
    x_position = 800.0f; // Assuming screen width is 800
    // Randomly generate y position for the gap
    y_position = static_cast<float>(rand() % 300); // Random y between 0 and 300
}

// Get x position method implementation
float Pipe::get_x_position() const {
    return x_position;
}

// Get y position method implementation
float Pipe::get_y_position() const {
    return y_position;
}

// Get width method implementation
float Pipe::get_width() const {
    return width;
}

// Get gap size method implementation
float Pipe::get_gap_size() const {
    return gap_size;
}