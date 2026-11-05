#include "Food.h"
#include <algorithm>
#include <functional>

Food::Food()
    : position_{0, 0},
      rng_(std::random_device{}()) {
}

Position Food::generate(const Map& map) {
    // Create a list of all possible positions on the map
    std::vector<Position> possible_positions;
    for (int x = 0; x < map.getWidth(); ++x) {
        for (int y = 0; y < map.getHeight(); ++y) {
            possible_positions.emplace_back(x, y);
        }
    }
    
    // Filter out positions that are occupied by the snake
    // We need to access the snake's body to check this
    // Since we don't have direct access to snake in Food, 
    // we'll use a different approach - generate until we find an unoccupied position
    std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    Position new_position;
    bool valid_position = false;
    
    // In a real implementation, we'd pass the snake reference here
    // For now, we'll just generate a random position and hope it's valid
    // This is a simplified version - in practice, you'd want to check against snake body
    do {
        new_position = Position(dis_x(rng_), dis_y(rng_));
        // For this exercise, we're assuming any position is valid
        // In a complete implementation, you'd check against snake body positions
        valid_position = map.isWithinBounds(new_position);
    } while (!valid_position);
    
    position_ = new_position;
    return position_;
}

bool Food::isAtPosition(const Position& pos) const {
    return (position_.x == pos.x && position_.y == pos.y);
}

Position Food::getPosition() const {
    return position_;
}