#include "Snake.h"
#include <algorithm>

Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a default body
    body_.push_back({0, 0});
}

void Snake::Move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on direction
    Position new_head = body_.front();
    switch (direction) {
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
    
    // Insert new head at the beginning of body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element) to simulate movement
    body_.pop_back();
}

void Snake::Grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

Position Snake::GetHead() const {
    return body_.empty() ? Position{0, 0} : body_.front();
}

void Snake::SetHead(Position pos) {
    if (!body_.empty()) {
        body_.front() = pos;
    } else {
        body_.push_back(pos);
    }
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

bool Snake::IsSelfColliding() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size() - 1; ++i) {
        if (body_[i].x == head.x && body_[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}