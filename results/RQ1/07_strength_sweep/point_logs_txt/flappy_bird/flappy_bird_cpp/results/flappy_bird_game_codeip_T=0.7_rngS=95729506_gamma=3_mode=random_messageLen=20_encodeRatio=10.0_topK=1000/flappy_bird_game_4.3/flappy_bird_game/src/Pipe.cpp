#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe()
    : x_(800.0),
      y_top_(0.0),
      y_bottom_(0.0),
      width_(kPipeWidth_),
      speed_(kPipeSpeed_),
      passed_(false) {
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe
    double pipe_height = std::rand() % 300 + 50; // Random height between 50 and 350
    
    // Set pipe positions
    y_top_ = pipe_height - kPipeGap_; // Top pipe goes up to the gap
    y_bottom_ = pipe_height; // Bottom pipe starts at the gap
    
    // Reset x position to the right edge
    x_ = 800.0;
    
    // Reset passed status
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