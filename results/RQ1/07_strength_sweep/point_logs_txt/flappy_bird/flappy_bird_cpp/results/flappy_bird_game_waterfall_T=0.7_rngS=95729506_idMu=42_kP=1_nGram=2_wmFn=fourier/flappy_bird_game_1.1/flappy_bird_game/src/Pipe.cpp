#include "Pipe.h"

Pipe::Pipe()
    : x_(800.0),
      y_top_(0.0),
      y_bottom_(0.0),
      width_(PIPE_WIDTH_),
      speed_(PIPE_SPEED_),
      passed_(false) {
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe
    const double min_height = 50.0;
    const double max_height = 400.0;
    const double top_pipe_height = min_height + (max_height - min_height) * (rand() / (RAND_MAX + 1.0));
    
    y_top_ = top_pipe_height - PIPE_GAP_ / 2.0;
    y_bottom_ = top_pipe_height + PIPE_GAP_ / 2.0;
    x_ = 800.0;  // Reset x position
    passed_ = false;  // Reset passed flag
}

double Pipe::getX() const {
    return x_;
}

double Pipe::getYTop() const {
    return y_top_;
}

double Pipe::getYBottom() const {
    return y_bottom_;
}

double Pipe::getWidth() const {
    return width_;
}

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

bool Pipe::hasPassed() const {
    return passed_;
}

void Pipe::setPassed(bool passed) {
    passed_ = passed;
}