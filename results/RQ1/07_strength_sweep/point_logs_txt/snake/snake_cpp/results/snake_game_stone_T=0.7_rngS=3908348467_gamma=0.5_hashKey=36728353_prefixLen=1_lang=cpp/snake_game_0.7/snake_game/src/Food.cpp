#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food() : position_{0, 0}, rng_(std::random_device{}()), x_dist_(0, 9), y_dist_(0, 9), is_consumed_(true) {}

Position Food::Generate(const Map& map) {
    if (!is_consumed_) {
        throw std::runtime_error("Cannot generate food when existing food is not consumed");
    }
    
    // Generate random position within map bounds
    position_.x = x_dist_(rng_);
    position_.y = y_dist_(rng_);
    
    is_consumed_ = false;
    return position_;
}

bool Food::IsAtPosition(const Position& pos) const {
    return !is_consumed_ && position_ == pos;
}

void Food::Consume() {
    is_consumed_ = true;
}