#include "Pipe.h"

// Default constructor implementation
Pipe::Pipe() 
    : x_(800.0),           // Start off-screen to the right
      y_top_(0.0),          // Top pipe starts at top
      y_bottom_(PIPE_GAP_), // Bottom pipe starts below the gap
      width_(PIPE_WIDTH_),
      speed_(PIPE_SPEED_),
      passed_(false) {}

// Move method implementation
void Pipe::move() {
    x_ -= speed_;
}

// Generate method implementation
void Pipe::generate() {
    // Reset position to the right side of the screen
    x_ = 800.0;
    
    // Generate random height for the top pipe (between 50 and 350)
    // This ensures there's enough space for the bird to pass through
    y_top_ = 50.0 + (rand() % 300);
    
    // Calculate bottom pipe position based on top pipe height and gap
    y_bottom_ = y_top_ + PIPE_GAP_;
    
    // Reset passed flag
    passed_ = false;
}

// Getter implementations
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

bool Pipe::getPassed() const {
    return passed_;
}