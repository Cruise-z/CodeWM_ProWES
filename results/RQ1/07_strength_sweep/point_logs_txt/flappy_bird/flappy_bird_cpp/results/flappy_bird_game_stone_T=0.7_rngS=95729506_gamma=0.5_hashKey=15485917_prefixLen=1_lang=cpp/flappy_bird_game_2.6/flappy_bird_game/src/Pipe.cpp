#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_position_(0.0f), 
      y_position_(0.0f),
      width_(50.0f),
      gap_size_(100.0f) {}

// Implement pipe movement - move leftward
void Pipe::move() {
    x_position_ -= 2.0f;  // Move pipe leftward at constant speed
}

// Implement pipe generation - set initial position and gap
void Pipe::generate(float x_position, float y_position, float gap_size) {
    x_position_ = x_position;
    y_position_ = y_position;
    gap_size_ = gap_size;
}

// Getter for x position
float Pipe::get_x_position() const {
    return x_position_;
}

// Getter for y position
float Pipe::get_y_position() const {
    return y_position_;
}

// Getter for width
float Pipe::get_width() const {
    return width_;
}

// Getter for gap size
float Pipe::get_gap_size() const {
    return gap_size_;
}