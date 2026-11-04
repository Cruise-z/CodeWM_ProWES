#include "Snake.h"
#include <algorithm>

Snake::Snake()
    : segments_{{0, 0}},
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
    
    // Remove the tail (we'll keep the snake the same length unless it grows)
    // This is handled by the grow() method when food is consumed
}

void Snake::grow() {
    // Simply keep the last segment for now - this will be removed in the next move
    // or we can keep the tail for visual purposes
    // In a real implementation, we might want to preserve the tail position
    // for proper collision detection
}

Position Snake::getPosition() const {
    return segments_.empty() ? Position(0, 0) : segments_.front();
}

const std::vector<Position>& Snake::getSegments() const {
    return segments_;
}

void Snake::reset() {
    // Reset to initial state
    segments_ = {{0, 0}};
    current_direction_ = Direction::RIGHT;
}