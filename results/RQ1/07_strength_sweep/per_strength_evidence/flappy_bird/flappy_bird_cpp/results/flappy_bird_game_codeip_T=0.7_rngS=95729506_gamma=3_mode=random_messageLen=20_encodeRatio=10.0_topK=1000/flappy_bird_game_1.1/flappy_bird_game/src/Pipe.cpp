#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_position_(0.0f), 
      y_position_(0.0f), 
      width_(50.0f), 
      height_(300.0f) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left (decrease x position)
    x_position_ -= 2.0f;  // Adjust this value to control pipe speed
}

// Generate method implementation
void Pipe::generate() {
    // Reset pipe to starting position
    x_position_ = 800.0f;  // Start pipe at right edge of screen
    
    // Generate random y position for pipe gap
    // Assuming screen height is 600px, and pipe gap is 150px
    // We'll place top pipe at random height between 50 and 400
    y_position_ = 50.0f + static_cast<float>(rand() % 350);
}

// Get x position getter
float Pipe::get_x_position() const {
    return x_position_;
}

// Get y position getter
float Pipe::get_y_position() const {
    return y_position_;
}

// Get width getter
float Pipe::get_width() const {
    return width_;
}

// Get height getter
float Pipe::get_height() const {
    return height_;
}