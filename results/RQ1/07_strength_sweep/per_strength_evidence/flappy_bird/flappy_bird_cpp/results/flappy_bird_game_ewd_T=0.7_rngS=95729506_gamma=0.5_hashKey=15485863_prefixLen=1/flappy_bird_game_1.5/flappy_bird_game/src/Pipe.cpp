#include "Pipe.h"

// Constructor implementation
Pipe::Pipe() : x_(800.0f), top_height_(0.0f), bottom_height_(0.0f) {}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_ -= kPipeSpeed_;
}

// Generate method implementation
void Pipe::generate(float x_position) {
    x_ = x_position;
    
    // Generate random heights for top and bottom pipes
    // Top pipe height is between 50 and 350
    top_height_ = 50.0f + static_cast<float>(rand() % 300);
    
    // Bottom pipe starts right below the top pipe with a gap
    bottom_height_ = top_height_ + kPipeGap_;
}

// GetX method implementation
float Pipe::GetX() const {
    return x_;
}

// GetTopHeight method implementation
float Pipe::GetTopHeight() const {
    return top_height_;
}

// GetBottomHeight method implementation
float Pipe::GetBottomHeight() const {
    return bottom_height_;
}

// IsOffScreen method implementation
bool Pipe::IsOffScreen() const {
    return x_ < -kPipeWidth_;
}