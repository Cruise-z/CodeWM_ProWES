#include "Pipe.h"

// Constructor implementation
Pipe::Pipe(float x, float y) 
    : x_(x), y_(y), width_(50.0f), gap_(150.0f) {}

// Implement move method to move the pipe leftward
void Pipe::move() {
    x_ -= SPEED_;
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

// Get the gap size of the pipe
float Pipe::getGap() const {
    return gap_;
}

// Check if the pipe is off screen
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

// Reset the pipe position
void Pipe::reset(float newX) {
    x_ = newX;
}