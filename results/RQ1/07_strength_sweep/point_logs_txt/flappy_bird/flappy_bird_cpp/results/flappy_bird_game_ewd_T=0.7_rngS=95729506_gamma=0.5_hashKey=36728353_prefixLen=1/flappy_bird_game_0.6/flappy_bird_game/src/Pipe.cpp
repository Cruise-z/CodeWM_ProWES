#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() 
    : x_(800.0f),  // Start off-screen to the right
      y_top_(0.0f),
      y_bottom_(0.0f),
      width_(PIPE_WIDTH),
      speed_(PIPE_SPEED) {
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
}

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate(float window_width, float window_height) {
    // Reset x position to right edge of screen
    x_ = window_width;
    
    // Generate random gap position
    const float min_gap_pos = 50.0f;
    const float max_gap_pos = window_height - PIPE_GAP - 50.0f;
    const float gap_position = min_gap_pos + static_cast<float>(std::rand()) / 
                              (static_cast<float>(RAND_MAX) / (max_gap_pos - min_gap_pos));
    
    // Set top and bottom pipe positions
    y_top_ = gap_position;
    y_bottom_ = gap_position + PIPE_GAP;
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

bool Pipe::isOffScreen() const {
    return x_ + width_ < 0.0f;
}

bool Pipe::hasPassed() const {
    // This would typically be set when the bird passes through the pipe
    // For now, returning false as default implementation
    return false;
}

void Pipe::setPassed(bool passed) {
    // This method would be used to mark a pipe as passed by the bird
    // Implementation depends on how the game tracks passed pipes
    // For now, it's a placeholder
    (void)passed; // Avoid unused parameter warning
}

void Pipe::reset() {
    x_ = 800.0f;  // Reset to right edge
    y_top_ = 0.0f;
    y_bottom_ = 0.0f;
}