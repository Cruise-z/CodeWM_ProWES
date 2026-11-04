#include "Pipe.h"

Pipe::Pipe() 
    : x_(800.0),  // Start off-screen to the right
      y_top_(0.0),
      y_bottom_(0.0),
      width_(PIPE_WIDTH_),
      speed_(PIPE_SPEED_),
      passed_(false) {
    generate(); // Initialize with random pipe positions
}

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe (keeping gap constant)
    const double min_height = 50.0;
    const double max_height = 400.0;
    y_top_ = min_height + (max_height - min_height) * static_cast<double>(rand()) / RAND_MAX;
    
    // Calculate bottom pipe position based on top pipe and gap
    y_bottom_ = y_top_ + PIPE_GAP_;
    
    // Reset passed flag when generating new pipes
    passed_ = false;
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

bool Pipe::getPassed() const {
    return passed_;
}