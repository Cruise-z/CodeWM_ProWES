#include "Pipe.h"

Pipe::Pipe()
    : x_position_(800.0),
      top_height_(0.0),
      bottom_height_(0.0),
      passed_(false) {
    generate();
}

void Pipe::move() {
    x_position_ -= SPEED_;
}

void Pipe::generate() {
    // Generate random heights for top and bottom pipes
    // Ensure there's enough gap between them
    top_height_ = 100.0 + static_cast<double>(rand() % 200);
    bottom_height_ = 600.0 - top_height_ - GAP_;
    x_position_ = 800.0;
    passed_ = false;
}

double Pipe::get_x_position() const {
    return x_position_;
}

double Pipe::get_top_height() const {
    return top_height_;
}

double Pipe::get_bottom_height() const {
    return bottom_height_;
}

bool Pipe::get_passed() const {
    return passed_;
}