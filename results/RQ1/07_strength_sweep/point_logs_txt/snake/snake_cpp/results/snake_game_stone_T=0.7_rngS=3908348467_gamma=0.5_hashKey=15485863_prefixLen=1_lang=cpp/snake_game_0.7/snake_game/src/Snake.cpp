#include "Snake.h"
#include <algorithm>

const Point Snake::kDefaultStartPos_ = {10, 10};
const int Snake::kDefaultDirection_ = 4; // RIGHT

Snake::Snake() 
    : direction_(kDefaultDirection_), 
      positions_({kDefaultStartPos_}) {}

bool Snake::move() {
    if (positions_.empty()) {
        return false;
    }

    // Calculate new head position based on direction
    Point new_head = positions_.front();
    switch (direction_) {
        case 1: // UP
            new_head.second -= 1;
            break;
        case 2: // DOWN
            new_head.second += 1;
            break;
        case 3: // LEFT
            new_head.first -= 1;
            break;
        case 4: // RIGHT
            new_head.first += 1;
            break;
        default:
            return false; // Invalid direction
    }

    // Insert new head position at the beginning
    positions_.insert(positions_.begin(), new_head);
    
    // Remove the tail (last element) to simulate movement
    positions_.pop_back();
    
    return true;
}

void Snake::grow() {
    // Add a new segment at the tail position
    if (!positions_.empty()) {
        positions_.push_back(positions_.back());
    }
}

void Snake::setDirection(int direction) {
    // Avoid 180-degree turns (e.g., if moving right, don't allow moving left)
    if ((direction == 1 && direction_ != 2) ||
        (direction == 2 && direction_ != 1) ||
        (direction == 3 && direction_ != 4) ||
        (direction == 4 && direction_ != 3)) {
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
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < positions_.size(); ++i) {
        if (positions_[i] == head) {
            return true;
        }
    }
    
    return false;
}