#include "Map.h"
#include <algorithm>

// Static constants definition
const int Map::kDefaultWidth_ = 20;
const int Map::kDefaultHeight_ = 20;

Map::Map()
    : width_(kDefaultWidth_), height_(kDefaultHeight_) {}

Map::Map(int width, int height)
    : width_(width), height_(height) {}

int Map::getWidth() const {
    return width_;
}

int Map::getHeight() const {
    return height_;
}

void Map::draw() const {
    // This is a placeholder implementation
    // In a real implementation, this would handle rendering the map boundaries
}

bool Map::isInBounds(const Point& point) const {
    return (point.first >= 0 && point.first < width_ && 
            point.second >= 0 && point.second < height_);
}

std::vector<Point> Map::getBoundaryPoints() const {
    std::vector<Point> boundary_points;
    
    // Add top and bottom boundaries
    for (int x = 0; x < width_; ++x) {
        boundary_points.emplace_back(x, 0);
        boundary_points.emplace_back(x, height_ - 1);
    }
    
    // Add left and right boundaries (excluding corners already added)
    for (int y = 1; y < height_ - 1; ++y) {
        boundary_points.emplace_back(0, y);
        boundary_points.emplace_back(width_ - 1, y);
    }
    
    return boundary_points;
}