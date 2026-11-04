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
    // Randomly generate top pipe height (between 50 and 400)
    // This creates a reasonable range for gameplay
    const double max_top_height = 400.0;
    const double min_top_height = 50.0;
    const double top_height = min_top_height + (max_top_height - min_top_height) * (rand() / (RAND_MAX + 1.0));
    
    y_top_ = top_height;
    y_bottom_ = top_height + kGapSize_; // Gap between pipes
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