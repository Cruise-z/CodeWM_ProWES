#include "Snake.h"
#include <stdexcept>

Snake::Snake() : positions_{{0, 0}}, current_direction_(Direction::RIGHT) {
    // Initialize snake with one segment at the origin, facing right
}

void Snake::move(Direction direction) {
    // Update direction
    current_direction_ = direction;
    
    // Calculate new head position based on current direction
    Position head = get_head();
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
    
    // Insert new head position at the beginning of the vector
    positions_.insert(positions_.begin(), head);
}

void Snake::grow() {
    // Grow the snake by adding a new segment at the tail
    // The tail position is the last element in the vector
    if (!positions_.empty()) {
        positions_.push_back(positions_.back());
    }
}

const std::vector<Position>& Snake::get_position() const {
    return positions_;
}

Position Snake::get_head() const {
    if (positions_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return positions_.front();
}