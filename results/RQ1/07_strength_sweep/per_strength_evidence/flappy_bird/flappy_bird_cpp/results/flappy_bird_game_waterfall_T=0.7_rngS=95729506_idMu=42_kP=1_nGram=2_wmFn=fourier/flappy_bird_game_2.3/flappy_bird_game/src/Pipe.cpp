#include "Pipe.h"

Pipe::Pipe(float x, float top_height, float bottom_height) 
    : x_(x), top_height_(top_height), bottom_height_(bottom_height) {}

void Pipe::move() {
    // Move pipe to the left (decrease x position)
    x_ -= 2.0f;
}

Pipe Pipe::generate() {
    // Generate a new pipe at the right edge of the screen
    // with random top height (between 50 and 250)
    float top_height = 50.0f + static_cast<float>(rand() % 201);  // Random number between 50 and 250
    float bottom_height = 400.0f - top_height - 100.0f;  // Ensure gap of 100 pixels
    
    return Pipe(400.0f, top_height, bottom_height);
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