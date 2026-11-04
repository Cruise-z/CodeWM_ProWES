#include "Pipe.h"

Pipe::Pipe(double x, double y)
    : x_(x)
    , y_(y) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate(double x, double y) {
    x_ = x;
    y_ = y;
}

double Pipe::getX() const {
    return x_;
}

double Pipe::getY() const {
    return y_;
}