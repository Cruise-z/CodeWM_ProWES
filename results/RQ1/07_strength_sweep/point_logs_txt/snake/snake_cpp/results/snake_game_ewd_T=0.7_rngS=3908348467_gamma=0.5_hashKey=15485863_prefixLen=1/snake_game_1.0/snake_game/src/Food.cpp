#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food() : rng_(std::random_device{}()) {
    // Initialize with a default invalid position
    position_ = {-1, -1};
}

void Food::Generate(const Map& map) {
    if (map.GetWidth() <= 0 || map.GetHeight() <= 0) {
        throw std::invalid_argument("Map dimensions must be positive");
    }

    // Create a set of all possible positions
    std::vector<Position> possible_positions;
    for (int x = 0; x < map.GetWidth(); ++x) {
        for (int y = 0; y < map.GetHeight(); ++y) {
            possible_positions.push_back({x, y});
        }
    }

    // Remove occupied positions (snake body and other obstacles if any)
    // For simplicity, we'll assume the snake is the only obstacle for now
    // In a more complex game, we'd check for all obstacles here
    
    // Find valid positions that are not occupied by the snake
    std::vector<Position> valid_positions;
    for (const auto& pos : possible_positions) {
        if (!map.IsOccupied(pos)) {
            valid_positions.push_back(pos);
        }
    }

    // If no valid positions found, throw an exception
    if (valid_positions.empty()) {
        throw std::runtime_error("No valid positions available for food generation");
    }

    // Choose a random valid position
    std::uniform_int_distribution<size_t> dist(0, valid_positions.size() - 1);
    position_ = valid_positions[dist(rng_)];
}

Position Food::GetPosition() const {
    return position_;
}

bool Food::IsConsumed() const {
    // Food is considered consumed when it's been eaten
    // In this implementation, we'll return true if position is invalid
    return position_.x < 0 || position_.y < 0;
}