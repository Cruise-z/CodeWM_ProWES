#include "Map.h"

Map::Map(int mapWidth, int mapHeight) : width(mapWidth), height(mapHeight) {
    // Initialize map with given dimensions
}

int Map::getWidth() const {
    return width;
}

int Map::getHeight() const {
    return height;
}

bool Map::isInBounds(int x, int y) const {
    return x >= 0 && x < width && y >= 0 && y < height;
}

bool Map::isValidPosition(int x, int y) const {
    return isInBounds(x, y);
}

void Map::draw() const {
    // Placeholder for map drawing logic
    // In a real implementation, this would render the map to console or graphics
}

void Map::reset() {
    // Reset map to initial state
    // Currently does nothing since width and height are set in constructor
}