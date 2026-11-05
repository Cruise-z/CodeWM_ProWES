#include "Pipe.h"

Pipe::Pipe(float x, float top_height) 
    : x_(x), top_height_(top_height), bottom_height_(0.0f) {}

Pipe Pipe::generate() {
    // Generate a pipe at x = 800 with random top height
    float x = 800.0f;
    float top_height = 100.0f + static_cast<float>(rand() % 300);  // Random height between 100 and 400
    return Pipe(x, top_height);
}

void Pipe::move() {
    // Move pipe to the left
    x_ -= 5.0f;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getTopHeight() const {
    return top_height_;
}

float Pipe::getBottomHeight() const {
    // Calculate bottom height based on screen height (assume 600) and gap (200)
    return 600.0f - top_height_ - 200.0f;
}