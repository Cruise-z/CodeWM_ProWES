#include "Snake.h"
#include <algorithm>

Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with initial length and position
    for (int i = 0; i < INITIAL_LENGTH; ++i) {
        body_.push_back({INITIAL_POSITION.x - i, INITIAL_POSITION.y});
    }
}

void Snake::Move() {
    if (body_.empty()) return;
    
    // Save the current head position
    Position new_head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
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
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element)
    body_.pop_back();
}

void Snake::Grow() {
    if (body_.empty()) return;
    
    // Get the position of the tail
    Position tail = body_.back();
    
    // Add new segment at the end (same position as tail)
    body_.push_back(tail);
}

void Snake::ChangeDirection(Direction new_direction) {
    // Prevent 180-degree turns
    if ((new_direction == Direction::UP && direction_ != Direction::DOWN) ||
        (new_direction == Direction::DOWN && direction_ != Direction::UP) ||
        (new_direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (new_direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = new_direction;
    }
}

const std::vector<Position>& Snake::GetBody() const {
    return body_;
}

Position Snake::GetHead() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

Direction Snake::GetDirection() const {
    return direction_;
}

bool Snake::CheckCollision(const Position& position) const {
    return std::find(body_.begin(), body_.end(), position) != body_.end();
}

bool Snake::CheckSelfCollision() const {
    if (body_.size() < 2) return false;
    
    Position head = GetHead();
    // Check if head collides with any body segment except the tail
    for (auto it = body_.begin() + 1; it != body_.end(); ++it) {
        if (*it == head) {
            return true;
        }
    }
    return false;
}