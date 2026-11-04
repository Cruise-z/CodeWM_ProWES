#include "Pipe.h"

Pipe::Pipe() : position_(800.0f), gap_position_(300.0f), passed_(false) {}

void Pipe::move() {
    position_ -= kSpeed_;
}

void Pipe::generate(float x) {
    position_ = x;
    gap_position_ = 100.0f + (rand() % 300); // Random gap position between 100 and 400
    passed_ = false;
}

float Pipe::getPosition() const {
    return position_;
}

float Pipe::getGapPosition() const {
    return gap_position_;
}

bool Pipe::isOffScreen() const {
    return position_ < kOffScreenThreshold_;
}

bool Pipe::hasBirdPassed(float bird_x) const {
    if (!passed_ && bird_x > position_ + kWidth_) {
        passed_ = true;
        return true;
    }
    return false;
}