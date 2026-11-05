#include "Map.h"

Map::Map(int width, int height)
    : width_(width),
      height_(height) {
}

int Map::GetWidth() const {
    return width_;
}

int Map::GetHeight() const {
    return height_;
}

bool Map::IsWithinBounds(int x, int y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}

void Map::Draw() const {
    // Placeholder for drawing functionality
    // In a real implementation, this would render the map
}