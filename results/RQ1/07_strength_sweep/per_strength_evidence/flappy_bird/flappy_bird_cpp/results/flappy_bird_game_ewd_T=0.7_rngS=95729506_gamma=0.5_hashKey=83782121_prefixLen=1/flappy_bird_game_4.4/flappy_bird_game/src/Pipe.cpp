#include "Pipe.h"

Pipe::Pipe()
    : position_(800.0),  // Start off-screen to the right
      gap_position_(300.0) {}  // Default gap position

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move pipe to the left at a constant speed
    position_ -= SPEED_;
}

void Pipe::generate() {
    // Reset pipe to starting position and generate new random gap
    position_ = 800.0;
    gap_position_ = 100.0 + (rand() % 300);  // Random gap position between 100 and 400
}

double Pipe::getPosition() const {
    return position_;
}

double Pipe::getGapPosition() const {
    return gap_position_;
}

bool Pipe::isOffScreen() const {
    // Check if pipe has moved completely off the screen to the left
    return position_ + WIDTH_ < OFF_SCREEN_THRESHOLD_;
}