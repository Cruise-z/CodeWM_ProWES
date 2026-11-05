#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake(const Map& map) 
    : map_(map),
      current_direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at the center of the map
    // This assumes the map has at least one cell
    segments_.push_back({static_cast<int>(map.getWidth() / 2), static_cast<int>(map.getHeight() / 2)});
}

void Snake::move(Direction direction) {
    // Update the current direction
    current_direction_ = direction;
    
    // Calculate new head position
    Position new_head = calculateNextHeadPosition(segments_.front(), direction);
    
    // Insert new head at the beginning of the segments vector
    segments_.insert(segments_.begin(), new_head);
}

void Snake::grow() {
    // Grow by adding a segment at the tail
    // We don't remove the tail segment because we want to extend the snake
    // The tail segment will be removed in the next move operation
    segments_.push_back(segments_.back());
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
    // Check if the head collides with any body segment
    Position head = segments_.front();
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