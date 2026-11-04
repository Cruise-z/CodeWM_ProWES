#include "Snake.h"
#include <stdexcept>

Snake::Snake() : body_{{0, 0}}, direction_{0, 1} {
    // Initialize snake with a single segment at origin and moving downward
}

void Snake::move(const std::pair<int, int>& direction) {
    if (body_.empty()) {
        throw std::runtime_error("Cannot move empty snake");
    }
    
    // Store current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    head.first += direction.first;
    head.second += direction.second;
    
    // Insert new head position at the beginning
    body_.insert(body_.begin(), head);
    
    // Direction is updated for future moves
    direction_ = direction;
}

void Snake::grow() {
    // If snake is empty, we cannot grow
    if (body_.empty()) {
        throw std::runtime_error("Cannot grow empty snake");
    }
    
    // Add a new segment at the tail (last position)
    body_.push_back(body_.back());
}

void Snake::setPosition(const std::pair<int, int>& position) {
    if (body_.empty()) {
        throw std::runtime_error("Cannot set position of empty snake");
    }
    
    // Update head position
    body_.front() = position;
}

std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Cannot get position of empty snake");
    }
    
    return body_.front();
}

size_t Snake::getLength() const {
    return body_.size();
}