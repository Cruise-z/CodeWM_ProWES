#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_position_(0.0f)
    , y_position_(0.0f)
    , width_(50.0f)
    , height_(300.0f) {}

// Move action implementation
void Pipe::move() {
    // Move pipe to the left (simulate scrolling)
    x_position_ -= 2.0f;  // Adjust this value to control pipe speed
}

// Generate action implementation
void Pipe::generate() {
    // Reset pipe position when it goes off screen
    if (x_position_ < -width_) {
        x_position_ = 800.0f;  // Reset to right side of screen
        // Randomize y position for variation
        y_position_ = static_cast<float>(rand() % 200) + 50.0f;
    }
}

// Get current x position
float Pipe::get_x_position() const {
    return x_position_;
}

// Get current y position
float Pipe::get_y_position() const {
    return y_position_;
}

// Get pipe width
float Pipe::get_width() const {
    return width_;
}

// Get pipe height
float Pipe::get_height() const {
    return height_;
}