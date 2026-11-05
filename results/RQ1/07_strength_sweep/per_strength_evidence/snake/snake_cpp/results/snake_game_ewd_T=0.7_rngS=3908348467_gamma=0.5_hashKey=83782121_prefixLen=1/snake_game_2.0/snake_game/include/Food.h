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
 * The Food class manages the food's position and provides methods to
 * generate new food at random locations and to consume food when the snake
 * collides with it.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance with default initial state.
     * 
     * Creates food at a default position. The actual position will be
     * determined by the generate() method.
     */
    Food();

    /**
     * @brief Generates new food at a random location on the game map.
     * 
     * Places the food at a random valid position that does not overlap
     * with the snake's current position.
     */
    void generate();

    /**
     * @brief Consumes the food, removing it from the game.
     * 
     * This method is called when the snake moves onto the food's position.
     * It marks the food as consumed and prepares it for regeneration.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the food is currently active (visible and available).
     * 
     * @return true if the food is active and can be consumed, false otherwise.
     */
    bool is_active() const;

private:
    /// @brief The x and y coordinates of the food
    std::pair<int, int> position_;

    /// @brief Flag indicating whether the food is currently active
    bool is_active_;
};

#endif // INCLUDE_FOOD_H_