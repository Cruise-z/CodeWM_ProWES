#include "Pipe.h"

Pipe::Pipe() 
    : x_position_(SCREEN_WIDTH_), 
      gap_position_(100.0) {}

void Pipe::move() {
    x_position_ -= SPEED_;
}

void Pipe::generate() {
    x_position_ = SCREEN_WIDTH_;
    gap_position_ = 100.0 + (rand() % 300);  // Random gap position between 100 and 400
}

bool Pipe::isOffScreen() const {
    return x_position_ + PIPE_WIDTH_ < 0;
}

double Pipe::getXPosition() const {
    return x_position_;
}

double Pipe::getGapPosition() const {
    return gap_position_;
}