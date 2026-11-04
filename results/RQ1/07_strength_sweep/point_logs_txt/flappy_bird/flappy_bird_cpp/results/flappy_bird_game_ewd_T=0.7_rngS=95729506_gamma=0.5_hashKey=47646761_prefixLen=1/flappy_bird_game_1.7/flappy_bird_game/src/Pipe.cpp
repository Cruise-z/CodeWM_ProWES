#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() 
    : x_(800.0), 
      y_top_(0.0),
      y_bottom_(0.0),
      width_(pipe_width_),
      speed_(pipe_speed_),
      passed_(false) {
    // Initialize random seed
    static bool initialized = false;
    if (!initialized) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        initialized = true;
    }
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_ -= speed_;
}

void Pipe::generate() {
    // Generate random height for the top pipe
    const int min_height = 50;
    const int max_height = 400;
    const int top_pipe_height = min_height + std::rand() % (max_height - min_height + 1);
    
    y_top_ = top_pipe_height;
    y_bottom_ = top_pipe_height + gap_size_;
    x_ = 800.0;  // Reset x position to right edge
    passed_ = false;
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

bool Pipe::getPassed() const {
    return passed_;
}