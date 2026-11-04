#include "Pipe.h"
#include <random>

Pipe::Pipe() : x_(800.0f), y_top_(0.0f), y_bottom_(0.0f), width_(kPipeWidth_), height_(0.0f), passed_(false) {
    generate();
}

void Pipe::move() {
    x_ -= kPipeSpeed_;
}

void Pipe::generate() {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(100, 500);
    
    // Generate random height for the top pipe
    int pipe_height = dis(gen);
    height_ = static_cast<float>(pipe_height);
    
    // Set positions
    y_top_ = height_ - kGapSize_;  // Top pipe starts from the top
    y_bottom_ = height_;           // Bottom pipe starts from the gap
    
    // Reset passed flag when generating new pipe
    passed_ = false;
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

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

bool Pipe::hasPassed() const {
    return passed_;
}

void Pipe::setPassed(bool passed) {
    passed_ = passed;
}

bool Pipe::collidesWith(const Bird& bird) const {
    float bird_x = bird.getX();
    float bird_y = bird.getY();
    float bird_radius = 15.0f;  // Assuming bird radius for collision detection
    
    // Check collision with top pipe
    if (bird_x + bird_radius > x_ && 
        bird_x - bird_radius < x_ + width_ &&
        bird_y + bird_radius > y_top_ && 
        bird_y - bird_radius < y_top_ + height_) {
        return true;
    }
    
    // Check collision with bottom pipe
    if (bird_x + bird_radius > x_ && 
        bird_x - bird_radius < x_ + width_ &&
        bird_y + bird_radius > y_bottom_ && 
        bird_y - bird_radius < y_bottom_ + height_) {
        return true;
    }
    
    return false;
}

void Pipe::reset() {
    x_ = 800.0f;
    passed_ = false;
}