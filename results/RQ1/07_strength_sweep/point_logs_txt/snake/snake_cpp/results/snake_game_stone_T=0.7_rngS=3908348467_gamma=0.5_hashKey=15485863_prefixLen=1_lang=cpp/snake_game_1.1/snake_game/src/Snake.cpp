#include "Snake.h"
#include <algorithm>

Snake::Snake() : current_direction_(Direction::RIGHT) {
    // Initialize snake with a default body (3 segments)
    body_.push_back({0, 0});
    body_.push_back({0, 1});
    body_.push_back({0, 2});
}

void Snake::Move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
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
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (last element) to simulate movement
    body_.pop_back();
}

void Snake::Grow() {
    // Get the position of the tail
    Position tail = body_.back();
    
    // Add a new segment at the tail position
    body_.push_back(tail);
}

Position Snake::GetHead() const {
    return body_.front();
}

void Snake::SetHead(Position pos) {
    body_.front() = pos;
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

bool Snake::IsSelfColliding() const {
    // Get the head position
    Position head = body_.front();
    
    // Check if head collides with any body segment (excluding head itself)
    auto head_it = body_.begin();
    ++head_it; // Skip the head
    
    return std::find(head_it, body_.end(), head) != body_.end();
}