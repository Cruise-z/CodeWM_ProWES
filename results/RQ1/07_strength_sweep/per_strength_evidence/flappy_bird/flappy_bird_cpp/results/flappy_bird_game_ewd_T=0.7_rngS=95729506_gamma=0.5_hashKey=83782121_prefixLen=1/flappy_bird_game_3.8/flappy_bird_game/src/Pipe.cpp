#include "Pipe.h"
#include <random>

Pipe::Pipe() : position_(SCREEN_WIDTH_), gap_position_(150.0) {}

Pipe::~Pipe() = default;

void Pipe::move() {
    position_ -= SPEED_;
}

void Pipe::generate() {
    // Generate a new random gap position between top and bottom edges
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(100, 500); // Random gap position
    
    gap_position_ = dis(gen);
    position_ = SCREEN_WIDTH_;
}

double Pipe::getPosition() const {
    return position_;
}

double Pipe::getGapPosition() const {
    return gap_position_;
}

bool Pipe::isOffScreen() const {
    return position_ + WIDTH_ < 0;
}