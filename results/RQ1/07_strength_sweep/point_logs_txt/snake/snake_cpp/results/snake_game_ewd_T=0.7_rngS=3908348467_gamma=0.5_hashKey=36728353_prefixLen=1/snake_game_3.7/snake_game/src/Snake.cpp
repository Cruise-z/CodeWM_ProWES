#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake(const Map& map) 
    : map_(map),
      current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the center of the map
    // For simplicity, we'll place it at position (0, 0) assuming it's valid
    segments_.push_back({0, 0});
}

void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Get the current head position
    Position head = segments_.front();
    
    // Calculate the new head position based on direction
    Position new_head = calculateNextHeadPosition(head, direction);
    
    // Insert the new head at the beginning of the segments vector
    segments_.insert(segments_.begin(), new_head);
    
    // Remove the tail segment (unless we're growing)
    segments_.pop_back();
}

void Snake::grow() {
    // Get the current tail position
    Position tail = segments_.back();
    
    // Add a new segment at the tail position (effectively making the snake longer)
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
    // Get the head position
    Position head = segments_.front();
    
    // Check if the head collides with any other segment (excluding the head itself)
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
            next_head.y -= 1;
            break;
        case Direction::DOWN:
            next_head.y += 1;
            break;
        case Direction::LEFT:
            next_head.x -= 1;
            break;
        case Direction::RIGHT:
            next_head.x += 1;
            break;
    }
    
    return next_head;
}