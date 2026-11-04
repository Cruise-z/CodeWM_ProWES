#include "Pipe.h"

Pipe::Pipe()
    : x_(0.0f), top_height_(0.0f), bottom_height_(0.0f), active_(false) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move pipe to the left
    x_ -= 5.0f;
}

void Pipe::generate() {
    // Generate new pipe at the right side of the screen
    x_ = 800.0f;  // Assuming screen width is 800
    top_height_ = 100.0f + static_cast<float>(rand() % 300);  // Random height between 100 and 400
    bottom_height_ = 600.0f - top_height_;  // Assuming screen height is 600
    active_ = true;
}

bool Pipe::isActive() const {
    return active_;
}

float Pipe::getPositionX() const {
    return x_;
}

float Pipe::getTopHeight() const {
    return top_height_;
}

float Pipe::getBottomHeight() const {
    return bottom_height_;
}