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
 * @brief Food entity managing generation and consumption.
 *
 * This class encapsulates the food's behavior including:
 * - Generation at random positions
 * - Consumption by the snake
 * - Position tracking
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     */
    Food();

    /**
     * @brief Generates new food at a random position.
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake Current snake instance to avoid placing food on snake
     */
    void Generate(std::int32_t map_width, std::int32_t map_height, const Snake& snake);

    /**
     * @brief Consumes the food, making it disappear.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The food position as a Point
     */
    const Point& GetPosition() const;

    /**
     * @brief Checks if food is currently active (visible).
     * 
     * @return True if food is active, false otherwise
     */
    bool IsConsumed() const;

 private:
    Point position_;  ///< Current position of the food
    bool consumed_;   ///< Flag indicating if food has been consumed
    std::mt19937 rng_;///< Random number generator
};

#endif  // INCLUDE_FOOD_H_