#include "Snake.h"
#include "Map.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake(const Map& map)
    : segments_{ {0, 0} },  // Start with one segment at origin
      current_direction_(Direction::RIGHT),
      map_(map) {}

void Snake::move(Direction direction) {
    // Prevent 180-degree turns
    if ((direction == Direction::UP && current_direction_ == Direction::DOWN) ||
        (direction == Direction::DOWN && current_direction_ == Direction::UP) ||
        (direction == Direction::LEFT && current_direction_ == Direction::RIGHT) ||
        (direction == Direction::RIGHT && current_direction_ == Direction::LEFT)) {
        return;
    }
    
    current_direction_ = direction;
    
    // Calculate new head position
    Position new_head = calculateNextHeadPosition(segments_.front(), direction);
    
    // Insert new head at the beginning
    segments_.insert(segments_.begin(), new_head);
    
    // Remove tail segment (unless growing)
    segments_.pop_back();
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    Position tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

const std::vector<Position>& Snake::getSegments() const {
    return segments_;
}

void Snake::setPosition(const Position& pos) {
    if (!map_.isValidPosition(pos)) {
        throw std::invalid_argument("Position is outside map boundaries");
    }
    
    segments_.clear();
    segments_.push_back(pos);
}

bool Snake::checkSelfCollision() const {
    if (segments_.empty()) {
        return false;
    }
    
    Position head = segments_.front();
    
    // Check if head collides with any body segment (skip the head itself)
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (head == segments_[i]) {
            return true;
        }
    }
    
    return false;
}

Position Snake::calculateNextHeadPosition(const Position& head, Direction direction) const {
    Position new_head = head;
    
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
    
    return new_head;
}