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

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position within the game grid.
 * It provides methods for generating new food at random locations
 * and consuming food when the snake interacts with it.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position. The actual position
     * will be set by the generate() method.
     */
    Food();

    /**
     * @brief Generates new food at a random location on the game map.
     * 
     * Places the food at a new random position that does not overlap
     * with the snake's current position.
     */
    void generate();

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * This method is called when the snake moves onto the food's position.
     * After consumption, the food is no longer considered active.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The row and column coordinates of the food.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if food is currently active (visible and consumable).
     * 
     * @return bool True if food is active, false otherwise.
     */
    bool is_active() const;

private:
    /** @brief The current position of the food */
    std::pair<int, int> position_;
    
    /** @brief Flag indicating whether food is currently active */
    bool is_active_;
};

#endif  // INCLUDE_FOOD_H_