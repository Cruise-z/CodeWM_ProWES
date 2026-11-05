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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <utility>
#include "Map.h"

/**
 * @brief Represents food in the game
 * 
 * This class handles the generation and consumption of food items
 * on the game map.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object
     * 
     * Initializes the food with no position (placed off-map).
     */
    Food();

    /**
     * @brief Generate food at a random valid position on the map
     * 
     * Places the food at a position that is not occupied by the snake.
     * 
     * @param map The game map to place food on
     */
    void generate(const Map& map);

    /**
     * @brief Consume the food
     * 
     * Marks the food as consumed, typically by moving it off the map.
     */
    void consume();

    /**
     * @brief Get the current position of the food
     * 
     * @return std::pair<int, int> The position of the food on the map
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if food is currently active/visible
     * 
     * @return true if food is active, false otherwise
     */
    bool is_active() const;

private:
    // Position of the food on the map
    std::pair<int, int> position_;
    
    // Whether food is currently visible/active
    bool active_;
};

#endif  // INCLUDE_FOOD_H_