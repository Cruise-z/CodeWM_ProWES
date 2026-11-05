#include "Snake.h"
#include "Map.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake()
    : segments_{{10, 10}},  // Initialize with one segment at center
      direction_(Direction::RIGHT),
      MAX_LENGTH(1000) {
}

void Snake::move() {
    if (segments_.empty()) {
        return;
    }

    // Get current head position
    Position head = segments_.front();
    
    // Calculate new head position based on direction
    Position new_head;
    switch (direction_) {
        case Direction::UP:
            new_head = {head.x, head.y - 1};
            break;
        case Direction::DOWN:
            new_head = {head.x, head.y + 1};
            break;
        case Direction::LEFT:
            new_head = {head.x - 1, head.y};
            break;
        case Direction::RIGHT:
            new_head = {head.x + 1, head.y};
            break;
    }
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), new_head);
    
    // Remove tail segment (unless growing)
    if (segments_.size() > 1) {
        segments_.pop_back();
    }
}

void Snake::grow() {
    if (segments_.empty()) {
        return;
    }
    
    // Get current tail position
    Position tail = segments_.back();
    
    // Add new segment at tail position
    segments_.push_back(tail);
}

Position Snake::getHeadPosition() const {
    if (segments_.empty()) {
        return {0, 0};
    }
    return segments_.front();
}

Direction Snake::getDirection() const {
    return direction_;
}

void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turn
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

std::size_t Snake::getLength() const {
    return segments_.size();
}

void Snake::setPosition(const Position& position) {
    segments_.clear();
    segments_.push_back(position);
}

bool Snake::checkSelfCollision() const {
    if (segments_.size() < 2) {
        return false;
    }
    
    Position head = segments_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    auto it = std::find(segments_.begin() + 1, segments_.end(), head);
    return (it != segments_.end());
}

bool Snake::checkWallCollision(const Map& map) const {
    if (segments_.empty()) {
        return false;
    }
    
    Position head = segments_.front();
    return !map.isValidPosition(head);
}