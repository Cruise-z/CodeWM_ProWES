#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float height) 
    : x_(x), y_(0.0f), width_(50.0f), height_(height) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left (decrease x position)
    x_ -= 2.0f;  // Adjust this value to change pipe speed
}

// Generate method implementation
void Pipe::generate(float x, float height) {
    x_ = x;
    height_ = height;
    // For a complete pipe setup, we might also set y_ based on height
    // This could be extended to generate both top and bottom pipes
    y_ = 0.0f;  // Default top pipe position
}

// Get X position
float Pipe::getX() const {
    return x_;
}

// Get Y position
float Pipe::getY() const {
    return y_;
}

// Get width
float Pipe::getWidth() const {
    return width_;
}

// Get height
float Pipe::getHeight() const {
    return height_;
}