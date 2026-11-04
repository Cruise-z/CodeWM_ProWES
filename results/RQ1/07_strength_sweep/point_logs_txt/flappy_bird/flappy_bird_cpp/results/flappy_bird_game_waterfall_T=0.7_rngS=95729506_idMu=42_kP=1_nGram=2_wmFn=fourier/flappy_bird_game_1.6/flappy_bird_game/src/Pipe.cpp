#include "Pipe.h"

Pipe::Pipe(float x, float top_height, float bottom_height)
    : x_(x), top_height_(top_height), bottom_height_(bottom_height) {}

void Pipe::move() {
    // Move the pipe to the left
    x_ -= 5.0f;
}

Pipe Pipe::generate(float screen_width) {
    // Generate a random height for the top pipe
    float top_height = 50.0f + static_cast<float>(rand() % 200);
    // Calculate bottom height based on screen height and top pipe height
    float bottom_height = 600.0f - top_height - 150.0f; // 150 is gap between pipes
    
    // Create and return the pipe
    return Pipe(screen_width, top_height, bottom_height);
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