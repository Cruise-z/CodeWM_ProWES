#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() 
    : x_position_(800.0)
    , top_height_(0.0)
    , bottom_height_(0.0)
    , passed_(false) {
    // Initialize random seed
    static bool initialized = false;
    if (!initialized) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        initialized = true;
    }
    generate();
}

void Pipe::move() {
    x_position_ -= SPEED_;
}

void Pipe::generate() {
    // Generate random heights for top and bottom pipes
    // Ensure there's enough gap between them
    const int min_height = 50;
    const int max_height = 400;
    const int gap = GAP_;
    
    top_height_ = static_cast<double>(min_height + std::rand() % (max_height - min_height - gap));
    bottom_height_ = 600.0 - top_height_ - gap;
    
    // Reset x position to right side of screen
    x_position_ = 800.0;
    passed_ = false;
}

double Pipe::get_x_position() const {
    return x_position_;
}

double Pipe::get_top_height() const {
    return top_height_;
}

double Pipe::get_bottom_height() const {
    return bottom_height_;
}

bool Pipe::get_passed() const {
    return passed_;
}