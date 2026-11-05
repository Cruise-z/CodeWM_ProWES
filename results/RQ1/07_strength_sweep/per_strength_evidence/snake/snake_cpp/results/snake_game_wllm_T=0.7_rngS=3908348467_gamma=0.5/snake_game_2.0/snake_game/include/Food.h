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
 * This class represents the food in the game, handling its generation
 * and consumption by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a random position on the map.
     * 
     * @param map The game map where food will be placed.
     */
    explicit Food(const Map& map);

    /**
     * @brief Generates new food at a random position.
     * 
     * Places the food at a random location on the map that does not
     * overlap with the snake's current position.
     * 
     * @param snake The snake whose position should be avoided.
     * @param map The game map where food will be placed.
     */
    void Generate(const Snake& snake, const Map& map);

    /**
     * @brief Consumes the food.
     * 
     * This method is called when the snake eats the food. It marks
     * the food as consumed and prepares for generating new food.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The current position of the food.
     */
    Point GetPosition() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return true if the food has been consumed, false otherwise.
     */
    bool IsConsumed() const;

private:
    // Position of the food
    Point position_;
    
    // Flag indicating if the food has been consumed
    bool is_consumed_;
    
    // Random number generator for positioning
    std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_