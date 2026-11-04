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

#include "Snake.h"
#include <random>

/**
 * @brief Represents the Food entity in the game
 * 
 * This class manages the food's position and provides functionality
 * for generating new food items and consuming existing ones.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance at a specific position
     * @param position Initial position of the food
     */
    explicit Food(const Point& position);

    /**
     * @brief Constructs a new Food instance at a random position
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake Reference to the snake to avoid placing food on snake
     */
    Food(std::int32_t map_width, std::int32_t map_height, const Snake& snake);

    /**
     * @brief Generates new food at a random position
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake Reference to the snake to avoid placing food on snake
     */
    void generate(std::int32_t map_width, std::int32_t map_height, const Snake& snake);

    /**
     * @brief Consumes the food, marking it as eaten
     * 
     * This method is called when the snake head occupies the same position
     * as the food. After consumption, the food should be regenerated.
     */
    void consume();

    /**
     * @brief Gets the current position of the food
     * @return Current food position
     */
    Point getPosition() const;

    /**
     * @brief Checks if the food has been consumed
     * @return True if food is consumed, false otherwise
     */
    bool isConsumed() const;

 private:
    Point position_;      ///< Current position of the food
    bool consumed_;       ///< Flag indicating if food has been consumed
    std::mt19937 rng_;    ///< Random number generator for food placement
};

#endif  // INCLUDE_FOOD_H_