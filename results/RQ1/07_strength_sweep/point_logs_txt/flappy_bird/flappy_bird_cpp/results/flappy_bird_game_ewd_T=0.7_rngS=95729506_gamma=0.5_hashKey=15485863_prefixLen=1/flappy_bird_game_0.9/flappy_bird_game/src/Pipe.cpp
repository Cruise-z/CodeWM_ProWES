#include "Pipe.h"

Pipe::Pipe()
    : x_position_(800.0),
      y_position_(0.0),
      width_(PIPE_WIDTH_),
      gap_(GAP_SIZE_),
      passed_bird_(false) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_position_ -= SPEED_;
}

void Pipe::generate() {
    // Reset pipe position to the right side of the screen
    x_position_ = 800.0;
    
    // Generate random y position for the gap (between 100 and 400)
    y_position_ = 100.0 + static_cast<double>(rand() % 300);
    
    // Reset passed bird flag
    passed_bird_ = false;
}

double Pipe::getPosition() const {
    return x_position_;
}

bool Pipe::hasPassedBird() const {
    return passed_bird_;
}