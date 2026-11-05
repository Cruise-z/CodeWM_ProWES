#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_(800.0),  // Start off-screen to the right
      y_top_(0.0),
      y_bottom_(0.0),
      width_(50.0),
      speed_(3.0),
      passed_(false) {
    generate();  // Generate initial pipe positions
}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= speed_;  // Move pipe to the left
}

// Generate method implementation
void Pipe::generate() {
    // Reset position to the right edge of the screen
    x_ = 800.0;
    
    // Generate random height for top pipe (between 50 and 300)
    const double max_top_height = 300.0;
    const double min_top_height = 50.0;
    y_top_ = min_top_height + static_cast<double>(rand()) / RAND_MAX * (max_top_height - min_top_height);
    
    // Calculate bottom pipe position and height
    const double gap = 150.0;  // Gap between top and bottom pipes
    y_bottom_ = y_top_ + gap;
    
    // Reset passed flag
    passed_ = false;
}

// Check if pipe is off screen
bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

// Get x position
double Pipe::getX() const {
    return x_;
}

// Get top pipe y position
double Pipe::getYTop() const {
    return y_top_;
}

// Get bottom pipe y position
double Pipe::getYBottom() const {
    return y_bottom_;
}

// Get pipe width
double Pipe::getWidth() const {
    return width_;
}