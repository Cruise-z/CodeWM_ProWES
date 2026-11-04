#include "Snake.h"
#include <algorithm>
#include <stdexcept>

Snake::Snake()
    : segments_{{0, 0}},
      direction_(Direction::RIGHT),
      previous_direction_(Direction::RIGHT) {}

void Snake::move(Direction dir) {
    // Prevent 180-degree turns
    if ((dir == Direction::UP && previous_direction_ == Direction::DOWN) ||
        (dir == Direction::DOWN && previous_direction_ == Direction::UP) ||
        (dir == Direction::LEFT && previous_direction_ == Direction::RIGHT) ||
        (dir == Direction::RIGHT && previous_direction_ == Direction::LEFT)) {
        return;
    }

    // Update previous direction
    previous_direction_ = direction_;

    // Update direction
    direction_ = dir;

    // Calculate new head position
    Position new_head = segments_.front();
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

    // Insert new head position
    segments_.insert(segments_.begin(), new_head);
}

void Snake::grow() {
    // Grow by adding a segment at the tail
    segments_.push_back(segments_.back());
}

Position Snake::get_position() const {
    if (segments_.empty()) {
        throw std::runtime_error("Snake has no segments");
    }
    return segments_.front();
}

void Snake::set_position(Position pos) {
    if (segments_.empty()) {
        segments_.push_back(pos);
    } else {
        segments_.front() = pos;
    }
}

uint16_t Snake::get_length() const {
    return static_cast<uint16_t>(segments_.size());
}

bool Snake::has_collided_with_self() const {
    if (segments_.size() < 2) {
        return false;
    }

    Position head = segments_.front();
    // Check if head collides with any other segment (excluding the head itself)
    for (size_t i = 1; i < segments_.size(); ++i) {
        if (segments_[i].x == head.x && segments_[i].y == head.y) {
            return true;
        }
    }
    return false;
}