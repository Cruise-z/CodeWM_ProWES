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
 * @brief Represents the food item in the Snake game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food items and handling consumption events.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates a new food item at a random position.
     * 
     * Places the food at a new location within the game map boundaries.
     * The position is chosen randomly, ensuring it doesn't overlap with
     * the snake's current position.
     */
    void generate();

    /**
     * @brief Handles the consumption of food by the snake.
     * 
     * Marks the food as consumed and prepares for generating a new food item.
     * This method is typically called when the snake's head occupies the same
     * position as the food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x,y coordinates of the food position
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the food is currently active (visible and consumable).
     * 
     * @return true if the food is active and can be consumed
     * @return false if the food has been consumed and needs regeneration
     */
    bool is_active() const;

private:
    std::pair<int, int> position_;  ///< The current position of the food item
    bool active_;                   ///< Flag indicating if food is currently visible and consumable
    static constexpr int kDefaultX_ = 5;   ///< Default x coordinate for food position
    static constexpr int kDefaultY_ = 5;   ///< Default y coordinate for food position
};

#endif  // INCLUDE_FOOD_H_