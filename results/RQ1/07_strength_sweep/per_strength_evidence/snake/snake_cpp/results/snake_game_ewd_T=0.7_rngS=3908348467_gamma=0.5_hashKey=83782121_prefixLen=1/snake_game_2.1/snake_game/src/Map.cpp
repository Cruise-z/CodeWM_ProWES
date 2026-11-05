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

/**
 * @brief Constructs a new Map instance with default dimensions.
 * 
 * Creates a map with standard dimensions of 20x20 grid cells.
 */
Map::Map() : width_(20), height_(20) {}

/**
 * @brief Constructs a new Map instance with specified dimensions.
 * 
 * @param width Width of the map in grid cells
 * @param height Height of the map in grid cells
 */
Map::Map(size_t width, size_t height) : width_(width), height_(height) {}

/**
 * @brief Checks if a given position is within the map boundaries.
 * 
 * @param position The position to check
 * @return true if the position is within the map
 * @return false if the position is outside the map
 */
bool Map::is_within_bounds(const Position& position) const {
    const auto& [x, y] = position;
    return x >= 0 && x < static_cast<int>(width_) && 
           y >= 0 && y < static_cast<int>(height_);
}

/**
 * @brief Gets the dimensions of the map.
 * 
 * @return Dimensions Width and height of the map
 */
Map::Dimensions Map::get_dimensions() const {
    return {width_, height_};
}

/**
 * @brief Draws the current state of the map.
 * 
 * This method would typically render the map to the screen,
 * showing the snake, food, and other game elements.
 */
void Map::draw() const {
    // Create a simple ASCII representation of the map
    std::cout << "Map dimensions: " << width_ << "x" << height_ << std::endl;
    
    // In a more complete implementation, this would draw the actual game state
    // For now, we just print the dimensions
    std::cout << "Drawing map..." << std::endl;
}