#include "Food.h"
#include "Map.h"
#include <algorithm>

Food::Food(const Map& map) : rng(std::random_device{}()), position{-1, -1} {
    // Initialize food at a random position
    generate(map, {});
}

void Food::generate(const Map& map, const std::vector<std::pair<int, int>>& snakeBody) {
    // Create a set of all possible positions on the map
    std::vector<std::pair<int, int>> possiblePositions;
    for (int x = 0; x < map.getWidth(); ++x) {
        for (int y = 0; y < map.getHeight(); ++y) {
            possiblePositions.emplace_back(x, y);
        }
    }
    
    // Remove positions occupied by the snake
    possiblePositions.erase(
        std::remove_if(possiblePositions.begin(), possiblePositions.end(),
            [&snakeBody](const std::pair<int, int>& pos) {
                return std::find(snakeBody.begin(), snakeBody.end(), pos) != snakeBody.end();
            }),
        possiblePositions.end()
    );
    
    // If there are valid positions, pick one randomly
    if (!possiblePositions.empty()) {
        std::uniform_int_distribution<size_t> dist(0, possiblePositions.size() - 1);
        position = possiblePositions[dist(rng)];
    } else {
        // If no valid positions, set to invalid position
        position = {-1, -1};
    }
}

void Food::consume() {
    // Mark food as consumed by setting position to invalid
    position = {-1, -1};
}

std::pair<int, int> Food::getPosition() const {
    return position;
}

bool Food::isConsumed() const {
    return position.first == -1 && position.second == -1;
}

void Food::reset(const Map& map) {
    // Reset food to initial state
    position = {-1, -1};
    generate(map, {});
}