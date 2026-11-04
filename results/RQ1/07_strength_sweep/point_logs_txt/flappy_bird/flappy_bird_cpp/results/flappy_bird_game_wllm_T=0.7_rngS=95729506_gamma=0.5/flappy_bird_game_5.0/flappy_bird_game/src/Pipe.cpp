#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_(100), top_height_(random() % 200 + 50), bottom_height_(random() % 200 + 50) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= 5;  // Pipe moves leftward
}

// Generate method implementation
void Pipe::generate() {
    x_ = 400;  // Reset pipe to right side of screen
    top_height_ = random() % 200 + 50;  // Random height for top pipe
    bottom_height_ = random() % 200 + 50;  // Random height for bottom pipe
}

// GetX method implementation
int Pipe::GetX() const {
    return x_;
}

// GetTopHeight method implementation
int Pipe::GetTopHeight() const {
    return top_height_;
}

// GetBottomHeight method implementation
int Pipe::GetBottomHeight() const {
    return bottom_height_;
}