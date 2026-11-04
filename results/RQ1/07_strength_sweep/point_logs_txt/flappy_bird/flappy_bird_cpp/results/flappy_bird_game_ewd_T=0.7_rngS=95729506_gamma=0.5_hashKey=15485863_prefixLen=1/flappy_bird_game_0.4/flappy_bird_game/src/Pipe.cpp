#include "Pipe.h"

// Constructor initializes pipe properties
Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),   // Default pipe width
      gap_(150.0f) {}   // Default gap size

// Move the pipe to the left
void Pipe::move() {
    x_ -= SPEED_;
}

// Generate a new pipe at specified position
void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

// Get current x position
float Pipe::getX() const {
    return x_;
}

// Get current y position
float Pipe::getY() const {
    return y_;
}

// Get pipe width
float Pipe::getWidth() const {
    return width_;
}

// Get gap size
float Pipe::getGap() const {
    return gap_;
}

// Check if pipe is off screen (x position is negative)
bool Pipe::isOffScreen() const {
    return x_ < -width_;
}