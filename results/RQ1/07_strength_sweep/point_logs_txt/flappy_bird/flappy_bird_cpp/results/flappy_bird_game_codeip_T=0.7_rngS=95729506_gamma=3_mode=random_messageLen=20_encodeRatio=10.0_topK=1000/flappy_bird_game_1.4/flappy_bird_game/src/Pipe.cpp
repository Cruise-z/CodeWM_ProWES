#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position_(0.0f), y_position_(0.0f) {}

// Move method implementation
void Pipe::move() {
    // Move pipe leftward at constant speed
    x_position_ -= kPipeSpeed_;
}

// Generate method implementation
void Pipe::generate() {
    // In a real implementation, this would set random y_position_
    // For now, we'll just ensure it's initialized
    if (y_position_ == 0.0f) {
        // Set a default y position for demonstration
        y_position_ = 100.0f;
    }
}

// Get x position method implementation
float Pipe::get_x_position() const {
    return x_position_;
}

// Get y position method implementation
float Pipe::get_y_position() const {
    return y_position_;
}

// Get pipe speed method implementation
float Pipe::get_pipe_speed() {
    return kPipeSpeed_;
}

// Get pipe gap method implementation
float Pipe::get_pipe_gap() {
    return kPipeGap_;
}

// Get pipe width method implementation
float Pipe::get_pipe_width() {
    return kPipeWidth_;
}