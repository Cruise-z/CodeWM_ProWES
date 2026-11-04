#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake(const Map& map) 
    : map_(map),
      current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the center of the map
    // For simplicity, we'll place it at position (5,5) assuming a 10x10 map
    segments_.push_back({5, 5});
}

void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Calculate new head position
    Position new_head = calculateNextHeadPosition(segments_.front(), direction);
    
    // Insert new head at the beginning of segments
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the tail segment (unless we're growing)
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
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (head == segments_[i]) {
            return true;
        }
    }
    
    return false;
}

Position Snake::calculateNextHeadPosition(const Position& head, Direction direction) const {
    Position next_head = head;
    
    switch (direction) {
        case Direction::UP:
            next_head.y--;
            break;
        case Direction::DOWN:
            next_head.y++;
            break;
        case Direction::LEFT:
            next_head.x--;
            break;
        case Direction::RIGHT:
            next_head.x++;
            break;
    }
    
    return next_head;
}