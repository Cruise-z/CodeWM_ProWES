#include "Pipe.h"

Pipe::Pipe(float x, float y) 
    : x_(x), 
      y_(y), 
      width_(50.0f), 
      gap_(150.0f) {}

void Pipe::move() {
    x_ -= SPEED_;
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

void Pipe::generate() {
    // Reset pipe position to the right side of the screen
    x_ = 800.0f; // Assuming screen width is 800
}