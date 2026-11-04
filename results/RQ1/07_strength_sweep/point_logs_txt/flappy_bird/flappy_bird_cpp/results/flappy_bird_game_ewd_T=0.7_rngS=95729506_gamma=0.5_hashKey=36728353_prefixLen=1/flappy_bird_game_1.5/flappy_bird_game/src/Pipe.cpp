#include "Pipe.h"

Pipe::Pipe() 
    : x_(800.0),  // Start off-screen to the right
      y_top_(0.0),
      y_bottom_(0.0),
      width_(kPipeWidth_),
      speed_(kPipeSpeed_),
      passed_(false) {
    generate(); // Initialize with random positions
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe
    // Ensure there's enough space for the bird to pass through
    const double gap_y = 100.0 + (rand() % 200); // Random Y position for gap
    
    y_top_ = gap_y - kGapSize_ / 2.0;
    y_bottom_ = gap_y + kGapSize_ / 2.0;
    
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