#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left at constant speed
    x_ -= SPEED_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get x position
float Pipe::getX() const {
    return x_;
}

// Get y position
float Pipe::getY() const {
    return y_;
}

// Get width
float Pipe::getWidth() const {
    return width_;
}

// Get gap
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    // Assume pipe is off screen if it moves completely off the left side of the screen
    return x_ + width_ < 0.0f;
}