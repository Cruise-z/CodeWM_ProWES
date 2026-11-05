#include "Snake.h"
#include <algorithm>

Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with three segments in a horizontal line
    positions_.push_back({10, 10});  // Head
    positions_.push_back({9, 10});   // Body
    positions_.push_back({8, 10});   // Tail
}

void Snake::move() {
    if (positions_.empty()) {
        return;
    }

    // Get current head position
    auto head = positions_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Insert new head position at the beginning
    positions_.insert(positions_.begin(), head);
    
    // Remove tail segment (last element)
    positions_.pop_back();
}

void Snake::grow() {
    if (positions_.empty()) {
        return;
    }
    
    // Get current tail position
    auto tail = positions_.back();
    
    // Add new segment at the end (tail position)
    positions_.push_back(tail);
}

void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turns
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

Snake::Direction Snake::getDirection() const {
    return direction_;
}

std::pair<int, int> Snake::getHeadPosition() const {
    if (positions_.empty()) {
        return {0, 0};
    }
    return positions_.front();
}

std::vector<std::pair<int, int>> Snake::getPositions() const {
    return positions_;
}

bool Snake::collidesWithSelf() const {
    if (positions_.size() < 2) {
        return false;
    }
    
    // Get head position
    auto head = positions_.front();
    
    // Check if head collides with any body segment
    // Skip the first element (head) and check against remaining positions
    auto body_segments = positions_;
    body_segments.erase(body_segments.begin());  // Remove head
    
    return std::find(body_segments.begin(), body_segments.end(), head) != body_segments.end();
}