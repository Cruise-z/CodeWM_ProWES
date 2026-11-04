/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Map.h"
#include <iostream>
#include <algorithm>

/**
 * @brief Constructs a new Map instance.
 * 
 * Initializes the map with specified width and height.
 * 
 * @param width The width of the map.
 * @param height The height of the map.
 */
Map::Map(int width, int height)
    : width_(width),
      height_(height) {
    // Initialize the grid with empty spaces
    grid_.resize(height_, std::vector<char>(width_, ' '));
}

/**
 * @brief Draws the current state of the game map.
 * 
 * Renders the map including the snake and food positions.
 * 
 * @param snake The snake to render on the map.
 * @param food The food to render on the map.
 */
void Map::Draw(const Snake& snake, const Food& food) const {
    // Reset the grid to empty spaces
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            grid_[y][x] = ' ';
        }
    }
    
    // Draw the snake
    const auto& segments = snake.GetSegments(); // Assuming Snake has GetSegments() method
    for (size_t i = 0; i < segments.size(); ++i) {
        const Point& segment = segments[i];
        if (i == 0) {
            // Head of the snake
            grid_[segment.y][segment.x] = 'H';
        } else {
            // Body of the snake
            grid_[segment.y][segment.x] = 'o';
        }
    }
    
    // Draw the food
    if (!food.IsConsumed()) {
        Point food_pos = food.GetPosition();
        grid_[food_pos.y][food_pos.x] = 'F';
    }
    
    // Draw the borders
    for (int x = 0; x < width_; ++x) {
        grid_[0][x] = '#';  // Top border
        grid_[height_ - 1][x] = '#';  // Bottom border
    }
    for (int y = 0; y < height_; ++y) {
        grid_[y][0] = '#';  // Left border
        grid_[y][width_ - 1] = '#';  // Right border
    }
    
    // Print the grid
    for (int y = 0; y < height_; ++y) {
        for (int x = 0; x < width_; ++x) {
            std::cout << grid_[y][x];
        }
        std::cout << std::endl;
    }
}

/**
 * @brief Gets the width of the map.
 * 
 * @return The width of the map.
 */
int Map::GetWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the map.
 * 
 * @return The height of the map.
 */
int Map::GetHeight() const {
    return height_;
}

/**
 * @brief Checks if a point is within the map boundaries.
 * 
 * @param point The point to check.
 * @return true if the point is within the map boundaries, false otherwise.
 */
bool Map::IsInBounds(const Point& point) const {
    return (point.x >= 0 && point.x < width_ && point.y >= 0 && point.y < height_);
}

/**
 * @brief Checks if a point collides with the snake's body.
 * 
 * @param point The point to check.
 * @param snake The snake to check against.
 * @return true if the point collides with the snake's body, false otherwise.
 */
bool Map::IsCollision(const Point& point, const Snake& snake) const {
    const auto& segments = snake.GetSegments(); // Assuming Snake has GetSegments() method
    return std::any_of(segments.begin(), segments.end(), 
                       [&point](const Point& segment) { 
                           return segment.x == point.x && segment.y == point.y; 
                       });
}