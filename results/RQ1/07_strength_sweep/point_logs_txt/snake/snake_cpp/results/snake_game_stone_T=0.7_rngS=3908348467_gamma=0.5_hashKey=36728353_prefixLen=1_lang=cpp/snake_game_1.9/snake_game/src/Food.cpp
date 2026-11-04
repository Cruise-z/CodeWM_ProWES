#include "Food.h"
#include <algorithm>
#include <functional>

Food::Food()
    : position_{0, 0},
      rng_{std::random_device{}()} {
}

Point Food::generate(const Map& map) {
    // Create a uniform distribution for x and y coordinates
    std::uniform_int_distribution<int16_t> xDist(0, static_cast<int16_t>(map.getWidth() - 1));
    std::uniform_int_distribution<int16_t> yDist(0, static_cast<int16_t>(map.getHeight() - 1));
    
    // Generate random position
    position_.x = xDist(rng_);
    position_.y = yDist(rng_);
    
    return position_;
}

bool Food::isAtPosition(const Point& position) const {
    return (position_.x == position.x && position_.y == position.y);
}

Point Food::getPosition() const {
    return position_;
}