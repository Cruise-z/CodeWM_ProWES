#include "Pipe.h"

Pipe::Pipe(float x, float top_height)
    : x_(x), top_height_(top_height) {
    // Calculate bottom height based on top height and pipe gap
    // Assuming a fixed pipe gap and screen height for simplicity
    const float pipe_gap = 150.0f;
    const float screen_height = 600.0f;
    bottom_height_ = screen_height - top_height - pipe_gap;
}

Pipe Pipe::generate() {
    // Generate a random top height for the pipe
    // Assuming screen height is 600 pixels and pipe gap is 150 pixels
    const float min_top_height = 50.0f;
    const float max_top_height = 400.0f;
    
    // Generate random top height within valid range
    float top_height = min_top_height + static_cast<float>(rand()) / 
                      (static_cast<float>(RAND_MAX / (max_top_height - min_top_height)));
    
    // Start pipe at right edge of screen
    const float start_x = 800.0f;  // Assuming screen width is 800
    
    return Pipe(start_x, top_height);
}

void Pipe::move() {
    // Move pipe to the left (decrease x position)
    x_ -= 5.0f;  // Move 5 pixels per frame
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getTopHeight() const {
    return top_height_;
}

float Pipe::getBottomHeight() const {
    return bottom_height_;
}