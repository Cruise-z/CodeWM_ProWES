#include "Pipe.h"

Pipe::Pipe() 
    : x_(800.0f), 
      y_top_(0.0f), 
      y_bottom_(0.0f), 
      width_(kPipeWidth_), 
      height_(0.0f) {}

void Pipe::move() {
    x_ -= kPipeSpeed_;
}

void Pipe::generate() {
    // Generate random height for the top pipe
    height_ = 100.0f + static_cast<float>(rand() % 200);
    
    // Calculate positions based on the generated height
    y_top_ = height_ - kGapSize_;
    y_bottom_ = height_;
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getYTop() const {
    return y_top_;
}

float Pipe::getYBottom() const {
    return y_bottom_;
}

float Pipe::getWidth() const {
    return width_;
}

float Pipe::getHeight() const {
    return height_;
}