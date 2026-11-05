#include "Snake.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake()
    : body_(initial_length_), 
      current_direction_(Direction::RIGHT) {
    // Initialize snake body at center of map
    // For a 20x20 map, center would be around (10,10)
    // But since we don't have map dimensions here, we'll just initialize
    // the body with default positions (0,0) for all segments
    for (auto& segment : body_) {
        segment = {0, 0};
    }
    
    // Set initial head position to (0,0) and rest of body behind it
    body_[0] = {0, 0};  // Head
    for (int i = 1; i < initial_length_; ++i) {
        body_[i] = {0, -i};  // Body segments positioned vertically below head
    }
}

void Snake::move(Direction dir) {
    // Update direction
    current_direction_ = dir;
    
    // Calculate new head position based on direction
    auto head = body_[0];
    switch (dir) {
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
    
    // Shift body segments (move each segment to where previous segment was)
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i-1];
    }
    
    // Set new head position
    body_[0] = head;
}

void Snake::grow() {
    // Add new segment at the tail (last element)
    if (!body_.empty()) {
        body_.push_back(body_.back());
    } else {
        // If snake is empty, initialize with one segment
        body_.push_back({0, 0});
    }
}

void Snake::setPosition(const std::pair<int, int>& pos) {
    if (!body_.empty()) {
        // Move head to specified position
        body_[0] = pos;
    }
}

std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_[0];  // Return head position
}

std::vector<std::pair<int, int>> Snake::getBody() const {
    return body_;
}

int Snake::getLength() const {
    return static_cast<int>(body_.size());
}