#include "Pipe.h"
#include <random>

Pipe::Pipe()
    : x_position_(800.0),
      top_height_(0.0),
      bottom_height_(0.0),
      passed_(false) {
    generate();
}

void Pipe::move() {
    x_position_ -= SPEED_;
}

void Pipe::generate() {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<> dis(100.0, 400.0);
    
    top_height_ = dis(gen);
    bottom_height_ = 600.0 - top_height_ - GAP_;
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