#include "Pipe.h"

// Constructor initializes pipe properties
Pipe::Pipe(float x, float y, float width, float gap) 
    : x_(x), y_(y), width_(width), gap_(gap) {}

// Move method updates the pipe's x position to simulate movement
void Pipe::move() {
    x_ -= kSpeed_;  // Move pipe leftward at constant speed
}

// Generate method resets the pipe's position (useful for recycling pipes)
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get the current x position of the pipe
float Pipe::getX() const {
    return x_;
}

// Get the current y position of the pipe
float Pipe::getY() const {
    return y_;
}

// Get the width of the pipe
float Pipe::getWidth() const {
    return width_;
}

// Get the gap size between top and bottom pipes
float Pipe::getGap() const {
    return gap_;
}

// Check if the pipe has moved off the screen (to the left)
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}