#include "Snake.h"
#include <algorithm>

Snake::Snake(const Position& head_position, int initial_length)
    : direction_(Direction::RIGHT) {
    // Initialize snake body with head position
    for (int i = 0; i < initial_length; ++i) {
        body_.push_back({head_position.x - i, head_position.y});
    }
}

void Snake::move(Direction dir) {
    // Update direction
    direction_ = dir;
    
    // Calculate new head position
    Position new_head = calculateNewHeadPosition(body_.front(), dir);
    
    // Add new head position
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element)
    body_.pop_back();
}

void Snake::grow() {
    // Get the position of the last segment (tail)
    Position tail = body_.back();
    
    // Add new segment at the end (same position as tail)
    body_.push_back(tail);
}

int Snake::getLength() const {
    return static_cast<int>(body_.size());
}

Position Snake::getHeadPosition() const {
    return body_.front();
}

const std::vector<Position>& Snake::getBody() const {
    return body_;
}

bool Snake::collidesWithSelf() const {
    // Check if head collides with any body segment (excluding head itself)
    Position head = body_.front();
    for (size_t i = 1; i < body_.size(); ++i) {
        if (body_[i] == head) {
            return true;
        }
    }
    return false;
}

Position Snake::calculateNewHeadPosition(const Position& current_head, Direction dir) const {
    Position new_head = current_head;
    switch (dir) {
        case Direction::UP:
            new_head.y -= 1;
            break;
        case Direction::DOWN:
            new_head.y += 1;
            break;
        case Direction::LEFT:
            new_head.x -= 1;
            break;
        case Direction::RIGHT:
            new_head.x += 1;
            break;
    }
    return new_head;
}