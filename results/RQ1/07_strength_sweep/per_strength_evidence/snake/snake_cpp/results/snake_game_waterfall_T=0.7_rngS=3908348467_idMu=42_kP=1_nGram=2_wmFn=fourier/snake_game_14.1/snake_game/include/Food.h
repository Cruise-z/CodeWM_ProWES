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
#include "Map.h"
#include <random>

/**
 * @brief Food entity class.
 *
 * Manages the food's position and generation logic within the game.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     *
     * Initializes the food at a random position on the map.
     *
     * @param map The game map used to determine valid food positions
     */
    explicit Food(const Map& map);

    /**
     * @brief Generates new food at a random valid position.
     *
     * Places food at a position that doesn't collide with the snake's body.
     *
     * @param snake The snake whose body positions must be avoided
     * @param map The game map used to determine valid positions
     */
    void Generate(const Snake& snake, const Map& map);

    /**
     * @brief Gets the current position of the food.
     *
     * @return The food position as a Position object
     */
    Position GetPosition() const;

    /**
     * @brief Consumes the food by moving it to a new position.
     *
     * This method should be called when the snake eats the food.
     * It will generate a new food position.
     *
     * @param snake The snake that ate the food
     * @param map The game map used to determine valid positions
     */
    void Consume(const Snake& snake, const Map& map);

 private:
    Position position_;  ///< Current food position
    std::mt19937 rng_;   ///< Random number generator
};

#endif  // INCLUDE_FOOD_H_