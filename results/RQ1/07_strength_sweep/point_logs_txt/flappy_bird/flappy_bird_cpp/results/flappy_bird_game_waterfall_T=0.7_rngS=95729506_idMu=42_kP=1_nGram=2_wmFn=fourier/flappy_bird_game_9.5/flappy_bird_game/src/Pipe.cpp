#include "Pipe.h"

// Constructor initializes pipe properties with default values
Pipe::Pipe() 
    : x_position_(400.0f),  // Start at the right edge of the screen
      y_position_(0.0f),    // Position will be randomized
      width_(50.0f),        // Standard pipe width
      gap_(150.0f) {        // Standard gap between top and bottom pipes
}

// Move method advances the pipe leftward to simulate scrolling
void Pipe::move() {
    x_position_ -= 2.0f;  // Move pipe leftward at a constant speed
}

// Generate method creates a new pipe at the right edge with random height
void Pipe::generate() {
    // Reset x position to the right edge
    x_position_ = 400.0f;
    
    // Generate random y position for the top pipe (between 50 and 300)
    // This ensures the pipe is always visible and leaves room for the gap
    y_position_ = 50.0f + static_cast<float>(rand() % 250);
}

// Getter method for pipe's X position
float Pipe::get_x_position() const {
    return x_position_;
}

// Getter method for pipe's Y position
float Pipe::get_y_position() const {
    return y_position_;
}

// Getter method for pipe's width
float Pipe::get_width() const {
    return width_;
}

// Getter method for pipe's gap
float Pipe::get_gap() const {
    return gap_;
}