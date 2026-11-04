#include "Snake.h"
#include <algorithm>

Snake::Snake()
    : segments_{Position(0, 0)},
      current_direction_(Direction::RIGHT) {}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = segments_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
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
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), head);
    
    // Remove tail (last element) to maintain snake length
    segments_.pop_back();
}

void Snake::grow() {
    // Get current tail position
    Position tail = segments_.back();
    
    // Add new segment at the tail position
    segments_.push_back(tail);
}

Position Snake::getPosition() const {
    return segments_.front();
}

const std::vector<Position>& Snake::getSegments() const {
    return segments_;
}

void Snake::reset() {
    // Clear existing segments
    segments_.clear();
    
    // Reset to initial state
    segments_.push_back(Position(0, 0));
    current_direction_ = Direction::RIGHT;
}