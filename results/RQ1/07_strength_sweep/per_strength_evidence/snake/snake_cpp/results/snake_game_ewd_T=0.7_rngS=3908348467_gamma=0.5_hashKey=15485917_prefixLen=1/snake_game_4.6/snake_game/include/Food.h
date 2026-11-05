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

#include <random>
#include "Snake.h"
#include "Map.h"

/**
 * @brief Food entity in the game
 * 
 * Manages the food item's position and generation logic.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param position Initial position of the food
     */
    explicit Food(const Point& position);

    /**
     * @brief Constructs a new Food instance at a random position.
     * 
     * @param map The game map to use for generating a valid random position
     * @param snake The snake to ensure food doesn't spawn on top of it
     */
    Food(const Map& map, const Snake& snake);

    /**
     * @brief Generates new food at a random valid position.
     * 
     * Ensures the new food position doesn't collide with the snake's body.
     * 
     * @param map The game map to use for generating a valid random position
     * @param snake The snake to ensure food doesn't spawn on top of it
     */
    void generate(const Map& map, const Snake& snake);

    /**
     * @brief Consumes the food, returning its position.
     * 
     * This method is typically called when the snake moves onto the food.
     * After consuming, the food position is reset to invalid.
     * 
     * @return Point Position where the food was consumed
     */
    Point consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point Position of the food
     */
    Point getPosition() const;

    /**
     * @brief Checks if food is currently active (valid position).
     * 
     * @return true if food has a valid position, false otherwise
     */
    bool isValid() const;

 private:
    Point position_;  ///< Current position of the food
    bool valid_;      ///< Flag indicating if food is currently valid/active
};

#endif  // INCLUDE_FOOD_H_