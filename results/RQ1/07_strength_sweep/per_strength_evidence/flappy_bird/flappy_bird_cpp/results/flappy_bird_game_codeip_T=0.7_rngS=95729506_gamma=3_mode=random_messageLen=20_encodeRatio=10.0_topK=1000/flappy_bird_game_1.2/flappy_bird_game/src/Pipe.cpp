#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_position_(0.0f), y_position_(0.0f) {}

// Move pipe implementation
void Pipe::move() {
    // Move pipe leftward (decrease x position) at pipe speed
    x_position_ -= kPipeSpeed_;
}

// Generate pipe implementation
void Pipe::generate() {
    // In a more complete implementation, this would set random y position
    // For now, we just ensure the pipe is initialized
    x_position_ = 800.0f; // Start off-screen to the right
    y_position_ = 0.0f;   // Default y position
}

// Get current x position
float Pipe::get_x_position() const {
    return x_position_;
}

// Get current y position
float Pipe::get_y_position() const {
    return y_position_;
}

// Get pipe speed
float Pipe::get_pipe_speed() {
    return kPipeSpeed_;
}

// Get pipe gap
float Pipe::get_pipe_gap() {
    return kPipeGap_;
}

// Get pipe width
float Pipe::get_pipe_width() {
    return kPipeWidth_;
}