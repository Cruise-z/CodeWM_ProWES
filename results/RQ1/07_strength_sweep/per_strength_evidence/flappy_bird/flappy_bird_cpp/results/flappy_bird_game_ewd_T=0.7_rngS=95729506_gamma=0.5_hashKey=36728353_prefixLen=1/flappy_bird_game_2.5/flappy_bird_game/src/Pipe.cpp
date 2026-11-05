#include "Pipe.h"

Pipe::Pipe()
    : x_position_(400.0f),
      y_position_(0.0f),
      width_(50.0f),
      height_(300.0f),
      passed_(false) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_position_ -= 2.0f;  // Move pipe to the left
}

void Pipe::generate() {
    // Reset pipe position and generate new random height
    x_position_ = 400.0f;
    y_position_ = 0.0f;
    height_ = 200.0f + static_cast<float>(rand() % 100);  // Random height between 200-300
    passed_ = false;
}