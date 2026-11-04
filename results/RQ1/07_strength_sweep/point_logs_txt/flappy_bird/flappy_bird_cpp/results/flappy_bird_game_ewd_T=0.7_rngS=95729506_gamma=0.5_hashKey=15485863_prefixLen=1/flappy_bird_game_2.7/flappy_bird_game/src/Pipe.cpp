#include "Pipe.h"

Pipe::Pipe(int x, int y) : x_(x), y_(y) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= kSpeed;
}

void Pipe::generate(int x, int y) {
    x_ = x;
    y_ = y;
}

int Pipe::GetX() const {
    return x_;
}

int Pipe::GetY() const {
    return y_;
}