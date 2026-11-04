#include "Pipe.h"
#include <cstdlib>
#include <ctime>

// Constructor implementation
Pipe::Pipe() : x_position_(800), top_height_(0), bottom_height_(0) {
    // Initialize random seed
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    generate();
}

// Destructor implementation
Pipe::~Pipe() = default;

// Move method implementation
void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

// Generate method implementation
void Pipe::generate() {
    // Generate random heights for top and bottom pipes
    top_height_ = std::rand() % (kMaxPipeHeight - kMinPipeHeight + 1) + kMinPipeHeight;
    bottom_height_ = 400 - top_height_ - kGapSize;
    
    // Reset x position to the right edge of the screen
    x_position_ = 800;
}

// Get x position method implementation
int Pipe::getXPosition() const {
    return x_position_;
}

// Get top height method implementation
int Pipe::getTopHeight() const {
    return top_height_;
}

// Get bottom height method implementation
int Pipe::getBottomHeight() const {
    return bottom_height_;
}