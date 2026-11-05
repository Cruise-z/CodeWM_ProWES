#include "Pipe.h"

// Constructor implementation with default values
Pipe::Pipe(float x, float y, float gap) 
    : x_(x), y_(y), gap_(gap), width_(50.0f), speed_(2.0f) {}

// Move method implementation - decreases x position to move pipe left
void Pipe::move() {
    x_ -= speed_;
}

// Generate method implementation - sets new position and gap values
void Pipe::generate(float x, float y, float gap) {
    x_ = x;
    y_ = y;
    gap_ = gap;
}

// Get x position getter
float Pipe::getX() const {
    return x_;
}

// Get y position getter
float Pipe::getY() const {
    return y_;
}

// Get gap getter
float Pipe::getGap() const {
    return gap_;
}

// Get width getter
float Pipe::getWidth() const {
    return width_;
}

// Get speed getter
float Pipe::getSpeed() const {
    return speed_;
}