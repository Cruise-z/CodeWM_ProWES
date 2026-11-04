#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y, float width, float gap) 
    : x_(x), y_(y), width_(width), gap_(gap) {}

// Move method implementation
void Pipe::move() {
    // Move pipe to the left by subtracting the speed
    x_ -= SPEED_;
}

// Generate method implementation
void Pipe::generate(float x, float y) {
    // Reset pipe position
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

// Get top pipe height
float Pipe::getTopHeight() const {
    // Top pipe height is the y position plus the gap
    return y_ + gap_;
}

// Get bottom pipe height
float Pipe::getBottomHeight() const {
    // Bottom pipe height is the screen height minus the gap
    // Assuming screen height is 600 for this implementation
    return 600.0f - gap_;
}