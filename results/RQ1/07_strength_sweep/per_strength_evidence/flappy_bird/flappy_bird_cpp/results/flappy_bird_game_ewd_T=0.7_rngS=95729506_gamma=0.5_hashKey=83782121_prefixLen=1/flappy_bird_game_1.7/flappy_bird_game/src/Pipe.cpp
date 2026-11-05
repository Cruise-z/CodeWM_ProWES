#include "Pipe.h"

Pipe::Pipe(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(50.0f), 
      gap_(150.0f) {}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate() {
    // Reset pipe to starting position (right side of screen)
    x_ = 800.0f; // Assuming screen width is 800px
    // Randomize y position to create gap
    y_ = 100.0f + static_cast<float>(rand() % 300); // Random y between 100 and 400
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getY() const {
    return y_;
}

float Pipe::getWidth() const {
    return width_;
}

float Pipe::getGap() const {
    return gap_;
}

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}