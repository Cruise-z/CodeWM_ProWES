#include "Snake.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake()
    : body_{INITIAL_POSITION},
      direction_(Direction::RIGHT) {}

void Snake::move(Direction dir) {
    // Update direction
    direction_ = dir;
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
    switch (dir) {
        case Direction::UP:
            new_head.second -= 1;
            break;
        case Direction::DOWN:
            new_head.second += 1;
            break;
        case Direction::LEFT:
            new_head.first -= 1;
            break;
        case Direction::RIGHT:
            new_head.first += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), new_head);
}

void Snake::grow() {
    // Add a new segment at the tail (last position in body_)
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

const std::vector<Position>& Snake::get_position() const {
    return body_;
}

bool Snake::is_self_collision() const {
    // Check if the head collides with any part of the body
    Position head = body_.front();
    // Start from index 1 to avoid comparing head with itself
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}

void Snake::reset() {
    body_.clear();
    body_.push_back(INITIAL_POSITION);
    direction_ = Direction::RIGHT;
}