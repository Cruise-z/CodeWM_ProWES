#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() 
    : x_(800.0),  // Starting X position off-screen to the right
      top_height_(0.0),
      bottom_height_(0.0) {
}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation - moves pipe to the left
void Pipe::move() {
    x_ -= kSpeed_;  // Move pipe leftward
}

// Generate method implementation - creates new pipe at random heights
void Pipe::generate() {
    // Generate random heights for top and bottom pipes
    // Top pipe height ranges from 50 to 300 pixels
    top_height_ = 50.0 + static_cast<double>(rand() % 251);
    // Bottom pipe starts below the top pipe with a gap
    bottom_height_ = top_height_ + kGap_;
}

// getX method implementation - returns current X position
double Pipe::getX() const {
    return x_;
}

// getTopHeight method implementation - returns height of top pipe
double Pipe::getTopHeight() const {
    return top_height_;
}

// getBottomHeight method implementation - returns height of bottom pipe
double Pipe::getBottomHeight() const {
    return bottom_height_;
}