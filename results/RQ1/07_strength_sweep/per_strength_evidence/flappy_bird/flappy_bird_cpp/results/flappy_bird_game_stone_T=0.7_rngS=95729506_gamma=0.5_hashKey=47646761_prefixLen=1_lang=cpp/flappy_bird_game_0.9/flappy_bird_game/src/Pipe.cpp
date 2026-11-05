#include "Pipe.h"

Pipe::Pipe() : position_(0) {}

void Pipe::move() {
    position_ += 1;
}

void Pipe::generate() {
    position_ = 0;
}

int Pipe::get_position() const {
    return position_;
}