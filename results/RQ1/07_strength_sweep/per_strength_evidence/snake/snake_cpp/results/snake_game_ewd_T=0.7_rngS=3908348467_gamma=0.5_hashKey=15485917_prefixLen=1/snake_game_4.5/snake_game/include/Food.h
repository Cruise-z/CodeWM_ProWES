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
 * @brief Represents the food item in the Snake game.
 * 
 * This class manages the food's position and lifecycle within the game.
 * It provides functionality for generating new food at random locations
 * and handling food consumption events.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a specified position. The food starts as active.
     * 
     * @param position The initial position of the food
     */
    explicit Food(std::pair<int, int> position);

    /**
     * @brief Generates new food at a random valid position on the map.
     * 
     * This method places the food at a location that is not occupied by the
     * snake's body. It ensures the food does not appear on top of the snake.
     * 
     * @param map The game map to generate food on
     */
    void generate(const Map& map);

    /**
     * @brief Consumes the food, making it inactive.
     * 
     * When called, this method marks the food as consumed, which will trigger
     * the snake to grow in the next game tick.
     */
    void consume();

    /**
     * @brief Checks if the food is currently active.
     * 
     * @return true if the food is active and can be consumed, false otherwise
     */
    bool is_active() const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The coordinates of the food as a pair (x, y)
     */
    std::pair<int, int> get_position() const;

 private:
    /// @brief The position of the food on the game map
    std::pair<int, int> position_;
    
    /// @brief Indicates whether the food is currently active and visible
    bool is_active_;
};

#endif  // INCLUDE_FOOD_H_