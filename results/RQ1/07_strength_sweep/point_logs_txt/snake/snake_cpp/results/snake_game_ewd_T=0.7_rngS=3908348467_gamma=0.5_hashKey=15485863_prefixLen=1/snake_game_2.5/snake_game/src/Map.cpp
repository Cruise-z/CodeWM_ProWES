#include "Map.h"
#include "Snake.h"
#include <iostream>

Map::Map(std::int32_t width, std::int32_t height)
    : width_(width),
      height_(height) {
}

void Map::draw() const {
    // This is a placeholder implementation for drawing the map
    // In a real implementation, this would interface with a graphics library
    std::cout << "Drawing map of size " << width_ << "x" << height_ << std::endl;
}

std::int32_t Map::getWidth() const {
    return width_;
}

std::int32_t Map::getHeight() const {
    return height_;
}

bool Map::isInBounds(const Snake& snake) const {
    // Get the head position of the snake
    Point head = snake.getHeadPosition();
    return isInBounds(head.x, head.y);
}

bool Map::isInBounds(const std::int32_t x, const std::int32_t y) const {
    return (x >= 0 && x < width_ && y >= 0 && y < height_);
}