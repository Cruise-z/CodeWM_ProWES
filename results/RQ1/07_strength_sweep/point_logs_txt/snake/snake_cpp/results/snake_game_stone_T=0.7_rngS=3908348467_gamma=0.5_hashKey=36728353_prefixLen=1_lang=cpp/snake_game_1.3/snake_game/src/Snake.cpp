#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake()
    : body_{{10, 10}},  // Default starting position
      current_direction_(Direction::RIGHT) {}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.second--;  // Move up (decrease row)
            break;
        case Direction::DOWN:
            head.second++;  // Move down (increase row)
            break;
        case Direction::LEFT:
            head.first--;   // Move left (decrease column)
            break;
        case Direction::RIGHT:
            head.first++;   // Move right (increase column)
            break;
    }
    
    // Insert new head position at beginning of body
    body_.insert(body_.begin(), head);
    
    // Remove tail segment (unless growing)
    body_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    auto tail = body_.back();
    
    // Add new segment at tail position
    body_.push_back(tail);
}

std::pair<int, int> Snake::getPosition() const {
    return body_.front();  // Head position
}

void Snake::setPosition(std::pair<int, int> position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

const std::vector<std::pair<int, int>>& Snake::getBody() const {
    return body_;
}

bool Snake::collidesWithSelf() const {
    if (body_.size() < 2) {
        return false;
    }
    
    auto head = body_.front();
    
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size() - 1; ++i) {
        if (head.first == body_[i].first && head.second == body_[i].second) {
            return true;
        }
    }
    
    return false;
}

bool Snake::isAtPosition(std::pair<int, int> position) const {
    for (const auto& segment : body_) {
        if (segment.first == position.first && segment.second == position.second) {
            return true;
        }
    }
    return false;
}