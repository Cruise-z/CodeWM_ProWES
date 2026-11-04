#include "Snake.h"
#include "Map.h"
#include <stdexcept>

Snake::Snake(Position initial_pos, Direction initial_dir)
    : direction_(initial_dir) {
    // Initialize snake body with single segment at initial position
    body_.push_back(initial_pos);
}

void Snake::Move() {
    if (body_.empty()) {
        return;
    }
    
    // Calculate new head position based on current direction
    Position new_head = CalculateNextPosition(body_.front(), direction_);
    
    // Insert new head at the beginning of the body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail segment (unless snake is growing)
    // Note: In a real implementation, this would be handled by a flag or similar mechanism
    // For now, we simply remove the last element to simulate movement
    if (!body_.empty()) {
        body_.pop_back();
    }
}

void Snake::ChangeDirection(Direction new_direction) {
    // Prevent 180-degree turns (can't reverse direction)
    if ((direction_ == Direction::UP && new_direction != Direction::DOWN) ||
        (direction_ == Direction::DOWN && new_direction != Direction::UP) ||
        (direction_ == Direction::LEFT && new_direction != Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && new_direction != Direction::LEFT)) {
        direction_ = new_direction;
    }
}

void Snake::Grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

Position Snake::GetPosition() const {
    if (body_.empty()) {
        return Position(0, 0);  // Default position if snake is empty
    }
    return body_.front();  // Return head position
}

std::vector<Position> Snake::GetBody() const {
    return body_;
}

void Snake::SetPosition(const Position& pos) {
    if (!body_.empty()) {
        body_.front() = pos;
    }
}

Direction Snake::GetDirection() const {
    return direction_;
}

Position Snake::CalculateNextPosition(const Position& current_pos, Direction dir) const {
    Position next_pos = current_pos;
    
    switch (dir) {
        case Direction::UP:
            next_pos.y -= 1;
            break;
        case Direction::DOWN:
            next_pos.y += 1;
            break;
        case Direction::LEFT:
            next_pos.x -= 1;
            break;
        case Direction::RIGHT:
            next_pos.x += 1;
            break;
    }
    
    return next_pos;
}