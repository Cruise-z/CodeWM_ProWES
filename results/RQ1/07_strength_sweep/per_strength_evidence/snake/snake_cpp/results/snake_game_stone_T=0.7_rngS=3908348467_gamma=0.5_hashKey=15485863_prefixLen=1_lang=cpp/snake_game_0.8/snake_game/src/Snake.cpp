#include "Snake.h"
#include <algorithm>

// Static constants definition
const Point Snake::kDefaultStartPos_ = {10, 10};
const int Snake::kDefaultDirection_ = 4; // RIGHT

Snake::Snake() 
    : direction_(kDefaultDirection_),
      positions_({kDefaultStartPos_}) {}

bool Snake::move() {
    if (positions_.empty()) {
        return false;
    }

    // Get current head position
    Point head = positions_.front();
    
    // Calculate new head position based on direction
    Point new_head;
    switch (direction_) {
        case 1: // UP
            new_head = {head.first, head.second - 1};
            break;
        case 2: // DOWN
            new_head = {head.first, head.second + 1};
            break;
        case 3: // LEFT
            new_head = {head.first - 1, head.second};
            break;
        case 4: // RIGHT
            new_head = {head.first + 1, head.second};
            break;
        default:
            return false; // Invalid direction
    }
    
    // Insert new head position at the beginning
    positions_.insert(positions_.begin(), new_head);
    
    // Remove tail segment (last element)
    positions_.pop_back();
    
    return true;
}

void Snake::grow() {
    if (positions_.empty()) {
        return;
    }
    
    // Get current tail position
    Point tail = positions_.back();
    
    // Add new segment at the tail position
    positions_.push_back(tail);
}

void Snake::setDirection(int direction) {
    // Validate direction (1=UP, 2=DOWN, 3=LEFT, 4=RIGHT)
    if (direction >= 1 && direction <= 4) {
        // Prevent 180-degree turns (e.g., can't go from RIGHT to LEFT)
        if ((direction == 1 && direction_ != 2) ||
            (direction == 2 && direction_ != 1) ||
            (direction == 3 && direction_ != 4) ||
            (direction == 4 && direction_ != 3)) {
            direction_ = direction;
        }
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