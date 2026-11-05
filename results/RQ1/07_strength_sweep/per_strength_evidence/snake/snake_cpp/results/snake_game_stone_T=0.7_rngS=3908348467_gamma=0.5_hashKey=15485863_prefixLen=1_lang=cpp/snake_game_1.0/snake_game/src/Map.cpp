#include "Map.h"
#include <iostream>

Map::Map(int width, int height) : dimensions(width, height) {
    // Initialize map with specified dimensions
}

void Map::draw() const {
    // Simple ASCII representation of the map
    // In a real implementation, this could be more sophisticated
    std::cout << "Map dimensions: " << dimensions.first << " x " << dimensions.second << std::endl;
}

std::pair<int, int> Map::getDimensions() const {
    return dimensions;
}

bool Map::isWithinBounds(int x, int y) const {
    return (x >= 0 && x < dimensions.first && y >= 0 && y < dimensions.second);
}

bool Map::isValidPosition(int x, int y) const {
    // In a more complex implementation, this might check if position is occupied
    // For now, just check if it's within bounds
    return isWithinBounds(x, y);
}