#include "Paddle.h"

// Static constants definition
const int Paddle::kSpeed = 10;
const int Paddle::kBoundary = 50;

// Constructor with default values
explicit Paddle::Paddle(int x, int y, int width)
    : x_(x),
      y_(y),
      width_(width) {
}

// Move the paddle left
void Paddle::move_left() {
    if (!is_at_left_edge()) {
        x_ -= kSpeed;
    }
}

// Move the paddle right
void Paddle::move_right() {
    if (!is_at_right_edge()) {
        x_ += kSpeed;
    }
}

// Getters for paddle position
int Paddle::get_x() const {
    return x_;
}

int Paddle::get_y() const {
    return y_;
}

int Paddle::get_width() const {
    return width_;
}

// Check if paddle is at left edge
bool Paddle::is_at_left_edge() const {
    return x_ <= kBoundary;
}

// Check if paddle is at right edge
bool Paddle::is_at_right_edge() const {
    // Assuming screen width is 800, so right boundary is 800 - width_
    const int kScreenWidth = 800;
    return x_ + width_ >= kScreenWidth - kBoundary;
}