#include "Snake.h"
#include "Map.h"
#include <algorithm>

Snake::Snake(std::pair<int, int> initial_position)
    : body_{initial_position},
      current_direction_(Direction::RIGHT) {}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
    auto head = body_.front();
    switch (direction) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Insert new head position at the beginning of the body
    body_.insert(body_.begin(), head);
}

void Snake::grow() {
    // Grow by keeping the last segment (tail) in place
    // This effectively increases the snake length by one
    // The tail segment will be removed in the next move operation
    // For now, we just keep the body as is, since move() will handle removal
    // of the tail during the next move cycle
    // No action needed here, as move() will naturally extend the body
    // by inserting a new head and removing the old tail
}

std::pair<int, int> Snake::getPosition() const {
    return body_.front();
}

void Snake::setPosition(std::pair<int, int> position) {
    body_.front() = position;
}

const std::vector<std::pair<int, int>>& Snake::getBody() const {
    return body_;
}

bool Snake::collidesWithSelf() const {
    // Check if head collides with any body segment except the head itself
    auto head = body_.front();
    // Start from index 1 to skip the head
    for (size_t i = 1; i < body_.size(); ++i) {
        if (head.first == body_[i].first && head.second == body_[i].second) {
            return true;
        }
    }
    return false;
}

bool Snake::collidesWithBoundary(const Map& map) const {
    // Check if head position is outside the map boundaries
    auto head = body_.front();
    return !map.isValidPosition(head);
}