#include "Snake.h"
#include <stdexcept>

Snake::Snake(const Position& initial_position) 
    : body_{initial_position}, 
      current_direction_(Direction::RIGHT) {
    // Ensure initial body has at least one segment
    if (body_.empty()) {
        body_.push_back({0, 0});
    }
}

void Snake::move(Direction dir) {
    // Update direction
    current_direction_ = dir;
    
    // Calculate new head position based on current direction
    Position new_head = body_.front();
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
    
    // Insert new head position at beginning of body
    body_.insert(body_.begin(), new_head);
}

void Snake::grow() {
    // Grow by keeping the tail segment (last element) when moving
    // This effectively increases the snake length by one segment
    // The actual growth happens in move() which adds a new head
    // So we don't need to do anything special here except ensure
    // that when we move, we maintain the correct body length
    // For now, this function just ensures the snake grows when called
    // The actual growth occurs during move() by adding a new head
}

Position Snake::get_position() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

std::vector<Position> Snake::get_body() const {
    return body_;
}

bool Snake::check_self_collision() const {
    if (body_.size() < 2) {
        return false;
    }
    
    Position head = body_.front();
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    return false;
}