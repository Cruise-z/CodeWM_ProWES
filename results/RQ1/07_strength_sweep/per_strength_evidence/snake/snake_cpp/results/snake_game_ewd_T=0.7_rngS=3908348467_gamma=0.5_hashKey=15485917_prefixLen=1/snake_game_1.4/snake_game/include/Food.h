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
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and lifecycle within the game.
 * It provides methods for generating food at random locations and consuming it.
 */
class Food {
 public:
    /// @brief Type alias for a coordinate pair (x, y)
    using Position = std::pair<int, int>;

    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default state (not consumed).
     * The actual position is set when generate() is called.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * Places the food at a random location that is not occupied by the snake.
     * This method should be called when food needs to be placed on the map.
     * 
     * @param map The game map to place the food on
     */
    void generate(const Map& map);

    /**
     * @brief Consumes the food.
     * 
     * Marks the food as consumed. After consumption, the food should be
     * regenerated using generate().
     */
    void consume();

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return bool True if the food has been consumed, false otherwise
     */
    bool isConsumed() const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Position The (x, y) coordinates of the food
     */
    Position getPosition() const;

 private:
    /// @brief The position of the food on the map
    Position position_;
    
    /// @brief Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif  // INCLUDE_FOOD_H_