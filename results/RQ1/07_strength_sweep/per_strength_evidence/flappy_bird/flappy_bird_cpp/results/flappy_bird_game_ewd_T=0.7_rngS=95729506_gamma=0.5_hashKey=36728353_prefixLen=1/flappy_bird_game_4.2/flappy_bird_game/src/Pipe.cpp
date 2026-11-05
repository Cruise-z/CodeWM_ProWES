#include "Pipe.h"

Pipe::Pipe() : x_(SCREEN_WIDTH_), gap_position_(300.0f) {}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate() {
    x_ = SCREEN_WIDTH_;
    gap_position_ = 100.0f + (rand() % 300); // Random gap position between 100 and 400
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getGapPosition() const {
    return gap_position_;
}

bool Pipe::isOffScreen() const {
    return x_ + WIDTH_ < 0.0f;
}

bool Pipe::hasPassed(float birdY) const {
    return x_ + WIDTH_ < 200.0f && birdY > gap_position_ - GAP_SIZE_ / 2.0f && birdY < gap_position_ + GAP_SIZE_ / 2.0f;
}