#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y, float gap) 
    : x_(x), y_(y), gap_(gap), width_(50.0f), speed_(2.0f) {}

// Move method implementation - decreases x position to move left
void Pipe::move() {
    x_ -= speed_;
}

// Generate method implementation - sets new x position
void Pipe::generate(float new_x) {
    x_ = new_x;
    y_ = 0.0f;  // Reset y position
}

// Getter for x position
float Pipe::getX() const {
    return x_;
}

// Getter for y position
float Pipe::getY() const {
    return y_;
}

// Getter for gap
float Pipe::getGap() const {
    return gap_;
}

// Getter for width
float Pipe::getWidth() const {
    return width_;
}

// Getter for speed
float Pipe::getSpeed() const {
    return speed_;
}