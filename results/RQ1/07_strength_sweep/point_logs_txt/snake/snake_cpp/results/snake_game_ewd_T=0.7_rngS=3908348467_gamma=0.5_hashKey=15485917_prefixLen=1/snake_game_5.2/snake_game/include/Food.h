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
 * This class manages the food's position and provides functionality for
 * generating new food items and checking if they have been consumed.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param position The initial position of the food
     */
    explicit Food(std::pair<int, int> position);

    /**
     * @brief Generates a new food item at a random position.
     * 
     * This method updates the food's position to a new random location.
     * The new position is guaranteed to be within the game map boundaries
     * and not overlapping with the snake's body.
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake_positions Current positions of the snake's body segments
     */
    void generate(int map_width, int map_height, 
                  const std::vector<std::pair<int, int>>& snake_positions);

    /**
     * @brief Checks if the food has been consumed by the snake.
     * 
     * @param snake_head_position Position of the snake's head
     * @return true if the food position matches the snake's head position
     * @return false otherwise
     */
    bool consume(const std::pair<int, int>& snake_head_position) const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The coordinates of the food
     */
    std::pair<int, int> get_position() const;

 private:
    /// @brief The current position of the food
    std::pair<int, int> position_;
};

#endif  // INCLUDE_FOOD_H_