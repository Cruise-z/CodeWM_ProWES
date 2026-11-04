#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : position_({10, 10}),
      direction_({1, 0}),  // Start moving right
      length_(1),
      body_{{10, 10}} {
}

void Snake::move() {
    // Calculate new head position based on current direction
    position_.first += direction_.first;
    position_.second += direction_.second;
    
    // Add new head position to body
    body_.insert(body_.begin(), position_);
    
    // Remove tail segment (unless snake is growing)
    if (body_.size() > static_cast<size_t>(length_)) {
        body_.pop_back();
    }
}

void Snake::grow() {
    // Increase snake length
    ++length_;
}

std::pair<int, int> Snake::getPosition() const {
    return position_;
}

void Snake::setPosition(const std::pair<int, int>& position) {
    position_ = position;
    // Update body to reflect new head position
    if (!body_.empty()) {
        body_[0] = position_;
    }
}

int Snake::getLength() const {
    return length_;
}

std::pair<int, int> Snake::getDirection() const {
    return direction_;
}

void Snake::setDirection(const std::pair<int, int>& direction) {
    // Prevent 180-degree turns
    if ((direction.first != 0 && direction.first == -direction_.first) ||
        (direction.second != 0 && direction.second == -direction_.second)) {
        return;
    }
    
    direction_ = direction;
}