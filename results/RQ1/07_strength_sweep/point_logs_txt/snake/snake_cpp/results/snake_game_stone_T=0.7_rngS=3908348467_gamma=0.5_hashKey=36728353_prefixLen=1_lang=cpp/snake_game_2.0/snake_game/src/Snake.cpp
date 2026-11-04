#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{10, 10}},  // Initialize snake with one segment at center
      current_direction_(Direction::RIGHT) {
}

Position Snake::getPosition() const {
    if (body_.empty()) {
        throw std::runtime_error("Snake has no body segments");
    }
    return body_[0];  // Head position
}

std::vector<Position> Snake::getBody() const {
    return body_;
}

int Snake::getLength() const {
    return static_cast<int>(body_.size());
}

void Snake::setPosition(const Position& pos) {
    if (body_.empty()) {
        body_.push_back(pos);
    } else {
        body_[0] = pos;
    }
}

void Snake::move(Direction dir) {
    if (body_.empty()) {
        return;
    }
    
    // Store current head position
    Position old_head = body_[0];
    
    // Calculate new head position based on direction
    Position new_head = calculateNewHeadPosition(old_head, dir);
    
    // Update current direction
    current_direction_ = dir;
    
    // Insert new head at beginning of body
    body_.insert(body_.begin(), new_head);
    
    // Remove tail (unless snake is growing)
    // In a full implementation, this would depend on whether snake grew
    // For now, we assume snake doesn't grow during regular movement
    // This behavior should be handled by the game logic
}

void Snake::grow() {
    // Grow snake by adding a segment at the tail
    if (!body_.empty()) {
        Position tail = body_.back();
        body_.push_back(tail);
    }
}

bool Snake::isAtPosition(const Position& pos) const {
    for (const auto& segment : body_) {
        if (segment.x == pos.x && segment.y == pos.y) {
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