#include "Pipe.h"

Pipe::Pipe() 
    : x_(400.0),           // Start pipe off-screen to the right
      y_top_(0.0),          // Top pipe starts at top
      y_bottom_(300.0),     // Bottom pipe starts below top pipe
      width_(50.0),         // Pipe width
      speed_(2.0),          // Movement speed
      passed_(false) {      // Initially not passed
}

void Pipe::move() {
    // Move pipe leftward at constant speed
    x_ -= speed_;
}

void Pipe::generate() {
    // Reset pipe to starting position
    x_ = 400.0;
    
    // Generate random heights for top and bottom pipes
    // Ensure there's enough space for the bird to pass through
    const double gap_size = 150.0;
    const double min_height = 50.0;
    const double max_height = 300.0 - gap_size - min_height;
    
    // Generate a random height for the top pipe
    y_top_ = min_height + (max_height - min_height) * 0.5;  // Simple middle value
    
    // Calculate bottom pipe position based on gap
    y_bottom_ = y_top_ + gap_size;
    
    // Reset passed flag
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

bool Pipe::isOffScreen() const {
    // Consider pipe off screen when it moves completely past the left edge
    return x_ + width_ < 0;
}

bool Pipe::hasPassed() const {
    return passed_;
}

void Pipe::setPassed(bool passed) {
    passed_ = passed;
}