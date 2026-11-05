#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() : x(800.0), topHeight(0.0), bottomY(0.0) {
    // Initialize random seed
    static bool initialized = false;
    if (!initialized) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        initialized = true;
    }
    generate();
}

void Pipe::move() {
    x -= SPEED;
}

void Pipe::generate() {
    // Generate random height for top pipe (between 50 and 400)
    topHeight = 50.0 + std::rand() % 350;
    bottomY = topHeight + GAP;
}

double Pipe::getX() const {
    return x;
}

double Pipe::getTopHeight() const {
    return topHeight;
}

double Pipe::getBottomY() const {
    return bottomY;
}

double Pipe::getWidth() const {
    return WIDTH;
}

bool Pipe::isOffScreen() const {
    return x + WIDTH < 0;
}

bool Pipe::hasPassed() const {
    return x + WIDTH < 200; // Assuming bird starts at x=200
}