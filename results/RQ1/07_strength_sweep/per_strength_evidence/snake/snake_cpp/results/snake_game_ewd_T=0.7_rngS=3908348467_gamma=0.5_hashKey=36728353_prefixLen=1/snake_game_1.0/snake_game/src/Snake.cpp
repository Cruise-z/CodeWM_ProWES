#include "Snake.h"
#include <stdexcept>

Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with a single segment at position (0, 0)
    positions_.push_back({0, 0});
}

void Snake::move() {
    if (positions_.empty()) {
        return;
    }

    // Get the current head position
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
    
    // Remove the tail segment (last element)
    positions_.pop_back();
}

void Snake::grow() {
    // Get the current tail position
    auto tail = positions_.back();
    
    // Add a new segment at the tail position
    positions_.push_back(tail);
}

void Snake::setDirection(Direction dir) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((dir == Direction::UP && direction_ != Direction::DOWN) ||
        (dir == Direction::DOWN && direction_ != Direction::UP) ||
        (dir == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (dir == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = dir;
    }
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

void Snake::setPosition(std::pair<int, int> position) {
    // Clear existing positions and set new head position
    positions_.clear();
    positions_.push_back(position);
}