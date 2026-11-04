#include "Pipe.h"

Pipe::Pipe(float x, float y, float width, float gap) 
    : x_(x), y_(y), width_(width), gap_(gap) {}

void Pipe::move() {
    // Move the pipe to the left at a constant speed
    x_ -= kSpeed_;
}

void Pipe::generate(float x, float y) {
    // Reset the pipe to a new position
    x_ = x;
    y_ = y;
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