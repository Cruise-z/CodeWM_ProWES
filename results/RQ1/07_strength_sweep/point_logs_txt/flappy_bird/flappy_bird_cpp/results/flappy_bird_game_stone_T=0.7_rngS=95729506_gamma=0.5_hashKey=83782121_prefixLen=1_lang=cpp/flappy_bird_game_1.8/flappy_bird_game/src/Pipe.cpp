#include "Pipe.h"

Pipe::Pipe(float x, float y) : x_(x), y_(y) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate(float x, float y) {
    x_ = x;
    y_ = y;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getY() const {
    return y_;
}