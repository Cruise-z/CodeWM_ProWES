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

bool Map::isValidPosition(int x, int y) const {
    return (x >= 0 && x < width && y >= 0 && y < height);
}

bool Map::isBoundary(int x, int y) const {
    return (x == 0 || x == width - 1 || y == 0 || y == height - 1);
}

void Map::draw() const {
    // Placeholder for rendering logic
    // In a real implementation, this would draw the map to console or graphics output
}

void Map::reset() {
    // Reset the map to initial state
    // Currently, this is a no-op since width and height are set in constructor
    // Could be extended to reset other properties if needed
}