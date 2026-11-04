#include "Snake.h"
#include <algorithm>

Snake::Snake()
    : body_{{5, 5}},  // Start with one segment at center
      direction_(Direction::RIGHT) {}

Point Snake::getPosition() const {
    return body_.front();
}

Direction Snake::getDirection() const {
    return direction_;
}

std::vector<Point> Snake::getBody() const {
    return body_;
}

void Snake::setPosition(const Point& position) {
    if (!body_.empty()) {
        body_.front() = position;
    }
}

void Snake::setDirection(Direction direction) {
    direction_ = direction;
}

void Snake::move() {
    if (body_.empty()) return;
    
    Point head = body_.front();
    switch (direction_) {
        case Direction::UP:
            head.y -= 1;
            break;
        case Direction::DOWN:
            head.y += 1;
            break;
        case Direction::LEFT:
            head.x -= 1;
            break;
        case Direction::RIGHT:
            head.x += 1;
            break;
    }
    
    // Insert new head position
    body_.insert(body_.begin(), head);
    
    // Remove tail (unless growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

void Snake::grow() {
    if (body_.empty()) return;
    
    // Add new segment at the end of the body
    body_.push_back(body_.back());
}

bool Snake::collidesWithSelf() const {
    if (body_.size() < 2) return false;
    
    Point head = body_.front();
    // Check if head collides with any body segment except the last one
    for (size_t i = 1; i < body_.size() - 1; ++i) {
        if (head == body_[i]) {
            return true;
        }
    }
    
    return false;
}

bool Snake::isAtPosition(const Point& position) const {
    return std::find(body_.begin(), body_.end(), position) != body_.end();
}