#include "Snake.h"
#include <algorithm>

Snake::Snake() : positions_{{DEFAULT_START_X, DEFAULT_START_Y}} {}

void Snake::move(const std::pair<int, int>& direction) {
    // Calculate new head position
    auto new_head = positions_.front();
    new_head.first += direction.first;
    new_head.second += direction.second;
    
    // Insert new head position at the beginning
    positions_.insert(positions_.begin(), new_head);
    
    // Remove the tail (last element)
    positions_.pop_back();
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    auto tail_position = positions_.back();
    
    // Add a new segment at the tail position
    positions_.push_back(tail_position);
}

const std::pair<int, int>& Snake::getHeadPosition() const {
    return positions_.front();
}

const std::vector<std::pair<int, int>>& Snake::getPositions() const {
    return positions_;
}

void Snake::setPosition(const std::pair<int, int>& position) {
    positions_.front() = position;
}

bool Snake::checkSelfCollision() const {
    // Get the head position
    auto head = positions_.front();
    
    // Check if head position matches any other segment position
    return std::any_of(positions_.begin() + 1, positions_.end(),
                       [&head](const std::pair<int, int>& segment) {
                           return segment == head;
                       });
}