#include "Pipe.h"
#include <random>

Pipe::Pipe()
    : x_(800.0f),
      y_top_(0.0f),
      y_bottom_(0.0f),
      width_(kPipeWidth_),
      height_(0.0f) {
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
    int random_height = dis(gen);
    
    // Set positions
    y_top_ = random_height - kGapSize_;
    y_bottom_ = random_height;
    height_ = kGapSize_;
    
    // Reset x position
    x_ = 800.0f;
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
    return false; // Simplified implementation
}

void Pipe::setPassed(bool passed) {
    // Simplified implementation
}

bool Pipe::collidesWith(const Bird& bird) const {
    float bird_x = bird.getX();
    float bird_y = bird.getY();
    
    // Simple collision detection
    if (bird_x + 20 > x_ && bird_x < x_ + width_) {
        if (bird_y < y_top_ + height_ || bird_y + 20 > y_bottom_) {
            return true;
        }
    }
    
    return false;
}

void Pipe::reset() {
    x_ = 800.0f;
    y_top_ = 0.0f;
    y_bottom_ = 0.0f;
    height_ = 0.0f;
}