#include "Food.h"
#include "Map.h"
#include <algorithm>

Food::Food(const Map& map) : rng(std::random_device{}()), position{-1, -1} {
    // Initialize food at a random position
    generate(map, {});
}

void Food::generate(const Map& map, const std::vector<std::pair<int, int>>& snakeBody) {
    // Create a list of all possible positions on the map
    std::vector<std::pair<int, int>> possiblePositions;
    for (int x = 0; x < map.getWidth(); ++x) {
        for (int y = 0; y < map.getHeight(); ++y) {
            // Skip positions that are occupied by the snake
            if (std::find(snakeBody.begin(), snakeBody.end(), std::make_pair(x, y)) == snakeBody.end()) {
                possiblePositions.push_back({x, y});
            }
        }
    }
    
    // If there are no possible positions, we can't generate food
    if (possiblePositions.empty()) {
        position = {-1, -1}; // Mark as invalid
        return;
    }
    
    // Choose a random position from the possible ones
    std::uniform_int_distribution<size_t> dist(0, possiblePositions.size() - 1);
    position = possiblePositions[dist(rng)];
}

void Food::consume() {
    // Mark food as consumed by setting position to invalid
    position = {-1, -1};
}

std::pair<int, int> Food::getPosition() const {
    return position;
}

bool Food::isConsumed() const {
    // Food is considered consumed if position is invalid (-1, -1)
    return position.first == -1 && position.second == -1;
}

void Food::reset(const Map& map) {
    // Reset food to initial state
    position = {-1, -1};
    generate(map, {});
}