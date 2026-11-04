#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float height) 
    : x_(x), y_(0.0f), width_(50.0f), height_(height) {}

// Move method implementation
void Pipe::move() {
    // Move the pipe to the left (decrease x position)
    x_ -= 5.0f;  // Adjust this value to change pipe speed
}

// Generate method implementation
void Pipe::generate(float x, float height) {
    x_ = x;
    height_ = height;
    y_ = 0.0f;  // Reset y position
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