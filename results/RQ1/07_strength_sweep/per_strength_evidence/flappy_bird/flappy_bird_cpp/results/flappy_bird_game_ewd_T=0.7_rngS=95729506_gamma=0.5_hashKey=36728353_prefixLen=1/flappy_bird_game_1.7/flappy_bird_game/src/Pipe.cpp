#include "Pipe.h"

Pipe::Pipe(float x, float y) 
    : x_(x),
      y_(y),
      width_(50.0f),
      height_(300.0f) {
}

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move pipe to the left (decrease x coordinate)
    x_ -= 2.0f;
}

void Pipe::generate(float x, float y) {
    // Reset pipe position
    x_ = x;
    y_ = y;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getY() const {
    return y_;
}