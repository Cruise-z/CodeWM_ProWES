#include "Snake.h"
#include <algorithm>

Snake::Snake() : direction_(Direction::RIGHT) {
    // Initialize snake with initial length
    for (int i = 0; i < INITIAL_LENGTH; ++i) {
        body_.push_back(Position(10 - i, 10));
    }
}

void Snake::Move() {
    if (body_.empty()) return;
    
    // Save current head position
    Position old_head = body_[0];
    
    // Calculate new head position based on direction
    Position new_head = old_head;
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
    
    // Shift body positions
    for (size_t i = body_.size() - 1; i > 0; --i) {
        body_[i] = body_[i-1];
    }
    
    // Set new head position
    body_[0] = new_head;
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

void Snake::Grow() {
    if (body_.empty()) return;
    
    // Get the position of the last segment
    Position tail = body_.back();
    
    // Add new segment at the end
    body_.push_back(tail);
}

Position Snake::GetHeadPosition() const {
    if (body_.empty()) {
        return Position(0, 0);
    }
    return body_[0];
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

Direction Snake::GetDirection() const {
    return direction_;
}

void Snake::SetPosition(const Position& pos) {
    if (!body_.empty()) {
        body_[0] = pos;
    }
}

Position Snake::GetPosition() const {
    return GetHeadPosition();
}