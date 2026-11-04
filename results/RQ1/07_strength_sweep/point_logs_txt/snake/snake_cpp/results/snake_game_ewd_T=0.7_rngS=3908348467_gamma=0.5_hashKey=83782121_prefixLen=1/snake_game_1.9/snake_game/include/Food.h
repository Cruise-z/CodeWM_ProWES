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
 * The Food class manages the food's position and provides methods for
 * generating new food items and consuming them. It encapsulates the
 * behavior related to food in the Snake game.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default initial state.
     * 
     * Creates a food item at a default position. The initial position
     * is undefined until generate() is called.
     */
    Food();

    /**
     * @brief Generates a new food item at a random position.
     * 
     * Places the food item at a random location on the game map,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(int map_width, int map_height);

    /**
     * @brief Consumes the food item.
     * 
     * Marks the food as consumed. After consumption, the food should
     * be regenerated at a new position.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * Returns the coordinates of the food item.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * Determines whether the food item is currently available for consumption.
     * 
     * @return true if the food has been consumed, false otherwise
     */
    bool is_consumed() const;

private:
    /// @brief The current position of the food item
    std::pair<int, int> position_;

    /// @brief Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif  // INCLUDE_FOOD_H_