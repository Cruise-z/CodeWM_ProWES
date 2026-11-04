#include "Snake.h"
#include <stdexcept>

Snake::Snake()
    : body_{{0, 0}},
      head_position_(0, 0),
      length_(1) {}

void Snake::move(std::pair<int, int> direction) {
    // Calculate new head position
    int new_x = head_position_.first + direction.first;
    int new_y = head_position_.second + direction.second;
    
    // Update head position
    head_position_ = {new_x, new_y};
    
    // Add new head position to body
    body_.insert(body_.begin(), head_position_);
    
    // Remove tail (last element) to maintain snake length
    body_.pop_back();
}

void Snake::grow() {
    // Add new segment at the end of the body (tail position)
    body_.push_back(body_.back());
    length_++;
}

std::pair<int, int> Snake::getPosition() const {
    return head_position_;
}

void Snake::setPosition(std::pair<int, int> position) {
    head_position_ = position;
    body_.clear();
    body_.push_back(position);
    length_ = 1;
}

int Snake::getLength() const {
    return length_;
}