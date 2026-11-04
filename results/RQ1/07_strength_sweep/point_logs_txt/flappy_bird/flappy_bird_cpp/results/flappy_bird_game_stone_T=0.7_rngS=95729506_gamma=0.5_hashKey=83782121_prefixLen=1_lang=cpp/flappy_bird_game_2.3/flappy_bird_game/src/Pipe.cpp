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
    // For simplicity, we'll use fixed values for consistent testing
    top_height_ = 100.0 + (rand() % 200);  // Random height between 100-300
    bottom_height_ = 600.0 - top_height_ - kGap_;  // Calculate bottom height to maintain gap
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