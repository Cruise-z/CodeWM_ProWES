#include "Pipe.h"
#include <random>

Pipe::Pipe() 
    : x_(800.0f),
      top_height_(0.0f),
      bottom_height_(0.0f) {
    generate();
}

void Pipe::move() {
    x_ -= SPEED_;
}

void Pipe::generate() {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_real_distribution<float> dis(100.0f, 400.0f);
    
    top_height_ = dis(gen);
    bottom_height_ = 600.0f - top_height_ - GAP_;
    x_ = 800.0f;
}

bool Pipe::is_off_screen() const {
    return x_ + PIPE_WIDTH_ < 0.0f;
}

float Pipe::get_x() const {
    return x_;
}

float Pipe::get_top_height() const {
    return top_height_;
}

float Pipe::get_bottom_height() const {
    return bottom_height_;
}