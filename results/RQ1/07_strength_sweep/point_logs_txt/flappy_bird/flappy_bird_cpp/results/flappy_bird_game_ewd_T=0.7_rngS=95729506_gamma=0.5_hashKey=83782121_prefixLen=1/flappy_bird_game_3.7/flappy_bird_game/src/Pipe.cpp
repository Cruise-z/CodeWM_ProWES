#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() : x_position_(800), top_height_(0), bottom_height_(0) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

void Pipe::generate() {
    // Generate random heights for top and bottom pipes
    // Ensure there's enough gap between them
    const int max_top_height = 400;  // Maximum height for top pipe
    const int min_top_height = 100;  // Minimum height for top pipe
    
    top_height_ = std::rand() % (max_top_height - min_top_height + 1) + min_top_height;
    bottom_height_ = 600 - top_height_ - kPipeGap;  // Adjust bottom pipe to maintain gap
    
    // Reset x position to the right edge of the screen
    x_position_ = 800;
}

int Pipe::getXPosition() const {
    return x_position_;
}

int Pipe::getTopHeight() const {
    return top_height_;
}

int Pipe::getBottomHeight() const {
    return bottom_height_;
}