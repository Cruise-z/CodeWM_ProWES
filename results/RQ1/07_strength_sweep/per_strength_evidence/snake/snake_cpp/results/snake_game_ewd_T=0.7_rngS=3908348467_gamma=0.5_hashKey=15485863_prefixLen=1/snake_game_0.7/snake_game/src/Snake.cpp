#include "Snake.h"
#include <algorithm>

const int Snake::DEFAULT_LENGTH = 3;
const int Snake::DEFAULT_X = 10;
const int Snake::DEFAULT_Y = 10;
const int Snake::DEFAULT_DIRECTION = 2; // Right

Snake::Snake() : direction_(DEFAULT_DIRECTION) {
    // Initialize snake with default position and length
    for (int i = 0; i < DEFAULT_LENGTH; ++i) {
        body_.push_back({DEFAULT_X - i, DEFAULT_Y});
    }
}

void Snake::move() {
    if (body_.empty()) return;
    
    // Save the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case 1: // Up
            head.second -= 1;
            break;
        case 2: // Right
            head.first += 1;
            break;
        case 3: // Down
            head.second += 1;
            break;
        case 4: // Left
            head.first -= 1;
            break;
    }
    
    // Insert new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail (last element)
    body_.pop_back();
}

void Snake::grow() {
    if (body_.empty()) return;
    
    // Get the position of the last segment (tail)
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

std::pair<int, int> Snake::getHeadPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

std::vector<std::pair<int, int>> Snake::getBodyPositions() const {
    return body_;
}

void Snake::setDirection(int direction) {
    // Validate direction (1=up, 2=right, 3=down, 4=left)
    if (direction >= 1 && direction <= 4) {
        direction_ = direction;
    }
}

int Snake::getDirection() const {
    return direction_;
}

bool Snake::checkSelfCollision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    auto head = body_.front();
    
    // Check if head collides with any body segment
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}