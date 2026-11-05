#include "Snake.h"
#include <algorithm>

Snake::Snake(const Position& start_position)
    : current_direction_(Direction::RIGHT) {
    segments_.push_back(start_position);
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Get current head position
    Position head = segments_.front();
    
    // Calculate new head position based on direction
    switch (direction) {
        case Direction::UP:
            head.y--;
            break;
        case Direction::DOWN:
            head.y++;
            break;
        case Direction::LEFT:
            head.x--;
            break;
        case Direction::RIGHT:
            head.x++;
            break;
    }
    
    // Insert new head position at the beginning
    segments_.insert(segments_.begin(), head);
    
    // Remove the tail segment (since we moved)
    segments_.pop_back();
}

void Snake::grow() {
    // Get the tail position (last segment)
    Position tail = segments_.back();
    
    // Add a new segment at the tail position
    segments_.push_back(tail);
}

Position Snake::getHeadPosition() const {
    return segments_.front();
}

const std::vector<Position>& Snake::getSegments() const {
    return segments_;
}

bool Snake::checkSelfCollision() const {
    // Get the head position
    Position head = segments_.front();
    
    // Check if head position matches any other segment (excluding the head itself)
    auto head_it = segments_.begin();
    ++head_it; // Skip the head
    
    return std::find(head_it, segments_.end(), head) != segments_.end();
}