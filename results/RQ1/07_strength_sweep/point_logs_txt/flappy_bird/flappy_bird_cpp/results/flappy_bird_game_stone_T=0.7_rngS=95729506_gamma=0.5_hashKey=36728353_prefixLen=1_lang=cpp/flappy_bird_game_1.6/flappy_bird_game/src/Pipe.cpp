#include "Pipe.h"

Pipe::Pipe() 
    : x_(SCREEN_WIDTH),
      y_top_(0.0),
      y_bottom_(0.0),
      width_(DEFAULT_WIDTH),
      gap_(DEFAULT_GAP),
      speed_(DEFAULT_SPEED) {
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for top pipe
    double pipe_height = 100.0 + (rand() % 300); // Random height between 100 and 400
    
    y_top_ = pipe_height - gap_; // Top pipe goes up to this height
    y_bottom_ = pipe_height;     // Bottom pipe starts at this height
}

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

double Pipe::getGap() const {
    return gap_;
}

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0;
}

bool Pipe::hasPassed(double birdX) const {
    return birdX > x_ + width_;
}