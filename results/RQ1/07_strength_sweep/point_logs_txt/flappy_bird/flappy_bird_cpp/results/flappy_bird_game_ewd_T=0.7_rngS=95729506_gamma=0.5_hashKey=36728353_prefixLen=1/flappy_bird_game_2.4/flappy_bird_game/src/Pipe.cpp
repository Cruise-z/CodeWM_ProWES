#include "Pipe.h"

Pipe::Pipe()
    : x_position_(400.0f),
      y_position_(0.0f),
      width_(50.0f),
      height_(300.0f),
      passed_(false) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move the pipe to the left
    x_position_ -= 2.0f;
}

void Pipe::generate() {
    // Generate a new pipe at the right side of the screen
    x_position_ = 400.0f;
    y_position_ = 100.0f + static_cast<float>(rand() % 200);
    passed_ = false;
}