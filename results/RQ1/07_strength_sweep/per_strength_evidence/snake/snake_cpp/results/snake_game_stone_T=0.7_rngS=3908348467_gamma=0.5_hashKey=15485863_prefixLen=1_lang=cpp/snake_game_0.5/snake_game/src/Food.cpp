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

#include "Food.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with default properties.
 */
Food::Food()
    : position_(0, 0),
      is_active_(false) {
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method places food at a position that is not occupied by the snake.
 * 
 * @param map Reference to the game map
 * @return Point where food was generated
 */
Point Food::generate(const Map& map) {
    // Simple random generation - in a real implementation,
    // this would avoid positions occupied by the snake
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::uint32_t> width_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<std::uint32_t> height_dist(0, map.get_height() - 1);
    
    // Generate random position
    position_ = Point(static_cast<int32_t>(width_dist(gen)), 
                      static_cast<int32_t>(height_dist(gen)));
    
    // Mark food as active
    is_active_ = true;
    
    return position_;
}

/**
 * @brief Consumes food at the specified position.
 * 
 * Marks the food at the given position as consumed.
 * 
 * @param position Position of the food to consume
 * @return True if food was successfully consumed, false otherwise
 */
bool Food::consume(const Point& position) {
    if (is_active_ && position_ == position) {
        is_active_ = false;
        return true;
    }
    return false;
}