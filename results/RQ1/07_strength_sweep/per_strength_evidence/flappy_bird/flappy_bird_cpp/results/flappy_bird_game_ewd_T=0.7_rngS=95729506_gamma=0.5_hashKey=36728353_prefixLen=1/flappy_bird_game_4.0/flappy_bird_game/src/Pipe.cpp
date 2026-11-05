#include "Pipe.h"
#include <random>

Pipe::Pipe() : x_(SCREEN_WIDTH_), gap_height_(0.0f) {
    // Initialize with a random gap height within the specified range
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<float> dis(GAP_MIN_, GAP_MAX_);
    
    gap_height_ = dis(gen);
}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate() {
    // Reset pipe to the right edge of the screen
    x_ = SCREEN_WIDTH_;
    
    // Generate a new random gap height
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<float> dis(GAP_MIN_, GAP_MAX_);
    
    gap_height_ = dis(gen);
}

float Pipe::getX() const {
    return x_;
}

float Pipe::getGapHeight() const {
    return gap_height_;
}

bool Pipe::isOffScreen() const {
    return x_ + WIDTH_ < 0.0f;
}

bool Pipe::hasPassed(float birdX) const {
    // Check if the bird has passed the pipe (birdX is greater than pipe's x coordinate)
    // This assumes the bird moves from left to right
    return birdX > x_ + WIDTH_;
}