#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() : x_position(SCREEN_WIDTH), top_height(0.0f), bottom_height(0.0f), passed(false) {
    // Seed the random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

Pipe::~Pipe() = default;

void Pipe::move() {
    x_position -= SPEED;
}

void Pipe::generate() {
    // Generate random height for the top pipe (between 50 and 400)
    top_height = static_cast<float>(std::rand() % 350 + 50);
    bottom_height = SCREEN_WIDTH - top_height - GAP;
    
    // Reset x position to the right edge
    x_position = SCREEN_WIDTH;
    
    // Reset passed flag
    passed = false;
}

float Pipe::getX() const {
    return x_position;
}

float Pipe::getTopHeight() const {
    return top_height;
}

float Pipe::getBottomHeight() const {
    return bottom_height;
}

bool Pipe::isOffScreen() const {
    return x_position + WIDTH < 0.0f;
}

bool Pipe::hasBeenPassed() const {
    return passed;
}

void Pipe::markAsPassed() {
    passed = true;
}