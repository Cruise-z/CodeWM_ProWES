#include "Pipe.h"

Pipe::Pipe(float x, float top_height) 
    : x_(x), top_height_(top_height) {
    // Calculate bottom pipe properties based on top pipe
    bottom_y_ = top_height_ + 100.0f;  // Space between pipes
    bottom_height_ = 300.0f - bottom_y_;  // Remaining height
}

void Pipe::move() {
    // Move pipe to the left
    x_ -= 2.0f;
}

Pipe Pipe::generate(float screen_width) {
    // Generate a random top height for the pipe
    float top_height = 50.0f + static_cast<float>(rand() % 150);
    return Pipe(screen_width, top_height);
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getTopHeight() const {
    return top_height_;
}

float Pipe::getBottomY() const {
    return bottom_y_;
}

float Pipe::getBottomHeight() const {
    return bottom_height_;
}