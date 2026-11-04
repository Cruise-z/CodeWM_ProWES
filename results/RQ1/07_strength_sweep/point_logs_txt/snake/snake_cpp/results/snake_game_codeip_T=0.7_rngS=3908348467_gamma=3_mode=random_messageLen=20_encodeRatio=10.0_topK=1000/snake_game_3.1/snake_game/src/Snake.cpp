#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : direction_(Direction::RIGHT),
      length_(1) {
    // Initialize snake body with single segment at origin
    body_.push_back({0, 0});
}

Snake::~Snake() = default;

void Snake::move() {
    if (body_.empty()) {
        return;
    }

    // Save current head position
    Position head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Insert new head position at beginning
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (unless growing)
    if (length_ > body_.size()) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Add new segment at the tail position
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
        ++length_;
    }
}

Position Snake::get_position() const {
    if (body_.empty()) {
        return {0, 0};  // Default position if empty
    }
    return body_.front();  // Return head position
}

size_t Snake::get_length() const {
    return length_;
}

void Snake::set_direction(Direction dir) {
    // Prevent 180-degree turns
    if ((dir == Direction::UP && direction_ != Direction::DOWN) ||
        (dir == Direction::DOWN && direction_ != Direction::UP) ||
        (dir == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (dir == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = dir;
    }
}

Direction Snake::get_direction() const {
    return direction_;
}