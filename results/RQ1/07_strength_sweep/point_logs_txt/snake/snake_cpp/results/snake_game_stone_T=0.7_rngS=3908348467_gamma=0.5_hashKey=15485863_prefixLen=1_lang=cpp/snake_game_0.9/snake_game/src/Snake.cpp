#include "Snake.h"
#include "Map.h"
#include <algorithm>

// Static constants definition
const Point Snake::kDefaultStartPos_ = {10, 10};
const int Snake::kDefaultDirection_ = 4; // RIGHT

Snake::Snake()
    : direction_(kDefaultDirection_),
      positions_({kDefaultStartPos_}) {}

bool Snake::move() {
    // Get current head position
    Point head = positions_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 1: // UP
            head.first--;
            break;
        case 2: // DOWN
            head.first++;
            break;
        case 3: // LEFT
            head.second--;
            break;
        case 4: // RIGHT
            head.second++;
            break;
        default:
            return false; // Invalid direction
    }
    
    // Insert new head position at the beginning
    positions_.insert(positions_.begin(), head);
    
    // Remove tail segment (last element)
    positions_.pop_back();
    
    // Check for self-collision
    return !collidesWithSelf();
}

void Snake::grow() {
    // Add a new segment at the tail (last position)
    if (!positions_.empty()) {
        positions_.push_back(positions_.back());
    }
}

void Snake::setDirection(int direction) {
    // Validate direction
    if (direction >= 1 && direction <= 4) {
        direction_ = direction;
    }
}

Point Snake::getHeadPosition() const {
    if (positions_.empty()) {
        return {-1, -1}; // Invalid position
    }
    return positions_.front();
}

std::vector<Point> Snake::getPositions() const {
    return positions_;
}

bool Snake::collidesWithSelf() const {
    if (positions_.size() < 2) {
        return false;
    }
    
    Point head = positions_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < positions_.size(); ++i) {
        if (positions_[i] == head) {
            return true;
        }
    }
    
    return false;
}