#include "Snake.h"
#include <algorithm>

Snake::Snake()
    : body_{{0, 0}},
      current_direction_(Direction::UP) {
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on direction
    Position new_head = body_.front();
    switch (direction) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    
    // Insert new head position at beginning of body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail segment (unless growing)
    body_.pop_back();
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    Position tail = body_.back();
    
    // Add new segment at the end (same position as tail)
    body_.push_back(tail);
}

Position Snake::getPosition() const {
    return body_.front();
}

void Snake::setPosition(const Position& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

uint16_t Snake::getLength() const {
    return static_cast<uint16_t>(body_.size());
}

bool Snake::checkSelfCollision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any other segment (excluding the head itself)
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}