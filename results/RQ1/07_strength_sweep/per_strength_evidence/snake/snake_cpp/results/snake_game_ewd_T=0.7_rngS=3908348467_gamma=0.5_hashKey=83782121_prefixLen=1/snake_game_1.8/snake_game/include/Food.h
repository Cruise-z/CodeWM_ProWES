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
 * @brief Represents the food item in the game that the snake can consume.
 * 
 * The Food class manages the position of the food item and provides methods
 * for generating new food and handling consumption events.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default initial state.
     * 
     * Creates a food item at a default position, typically used before
     * the game starts or when initializing a new food item.
     */
    Food();

    /**
     * @brief Generates a new food item at a random position.
     * 
     * Places the food at a random location within the game map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     */
    void generate();

    /**
     * @brief Generates a new food item at a specified position.
     * 
     * Places the food at a specific (x,y) coordinate. This method is useful
     * for testing or when placing food at predetermined locations.
     * 
     * @param x The x-coordinate for the food position
     * @param y The y-coordinate for the food position
     */
    void generate(int x, int y);

    /**
     * @brief Handles the consumption of food by the snake.
     * 
     * When called, this method marks the food as consumed and prepares
     * it for regeneration in the next game cycle.
     */
    void consume();

    /**
     * @brief Gets the current position of the food item.
     * 
     * @return std::pair<int, int> The x,y coordinates of the food item.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the food item is currently active (visible and consumable).
     * 
     * @return bool True if the food is active and can be consumed, false otherwise.
     */
    bool is_active() const;

private:
    /// @brief The current position of the food item as (x,y) coordinates
    std::pair<int, int> position_;

    /// @brief Flag indicating whether the food item is currently active
    bool active_;
};

#endif  // INCLUDE_FOOD_H_