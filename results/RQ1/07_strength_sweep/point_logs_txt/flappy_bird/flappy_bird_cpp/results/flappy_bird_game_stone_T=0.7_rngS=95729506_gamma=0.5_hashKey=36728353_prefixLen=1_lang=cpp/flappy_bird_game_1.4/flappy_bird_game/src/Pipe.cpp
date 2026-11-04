#include "Pipe.h"

Pipe::Pipe() 
    : x_(800.0),  // Start off-screen to the right
      y_top_(0.0),
      y_bottom_(0.0),
      width_(PIPE_WIDTH_),
      speed_(PIPE_SPEED_),
      passed_(false) {
    generate(); // Initialize pipe positions
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe
    const double min_height = 50.0;
    const double max_height = 400.0;
    const double top_height = min_height + (max_height - min_height) * (rand() / (RAND_MAX + 1.0));
    
    y_top_ = top_height;
    y_bottom_ = top_height + PIPE_GAP_;
    x_ = 800.0; // Reset x position
    passed_ = false; // Reset passed flag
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