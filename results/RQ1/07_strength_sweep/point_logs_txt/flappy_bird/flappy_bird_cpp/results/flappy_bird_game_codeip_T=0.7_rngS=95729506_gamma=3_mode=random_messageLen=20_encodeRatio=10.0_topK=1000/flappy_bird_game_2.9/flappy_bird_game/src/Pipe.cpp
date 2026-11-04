#include "Pipe.h"

Pipe::Pipe() : x_(400.0), y_top_(0.0), y_bottom_(0.0), passed_(false) {
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    // Move pipe to the left
    x_ -= 3.0;
}

void Pipe::generate() {
    // Generate new pipe at the right side of the screen
    x_ = 400.0;
    
    // Randomly generate top and bottom pipe heights
    // Assuming screen height is 600px and pipe gap is 150px
    const double pipe_gap = 150.0;
    const double min_height = 50.0;
    const double max_height = 400.0;
    
    // Generate random height for top pipe
    y_top_ = min_height + static_cast<double>(rand()) / RAND_MAX * (max_height - min_height);
    
    // Bottom pipe starts right below the top pipe
    y_bottom_ = y_top_ + pipe_gap;
    
    // Reset passed flag when generating new pipe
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