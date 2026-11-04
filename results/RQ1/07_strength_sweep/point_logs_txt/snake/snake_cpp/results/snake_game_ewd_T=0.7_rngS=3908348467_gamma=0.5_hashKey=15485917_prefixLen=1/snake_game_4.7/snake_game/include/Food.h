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
 * This class manages the food item's position and generation logic.
 * It ensures that food is never generated on top of the snake's body.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param map The game map to ensure food doesn't spawn on snake
     */
    explicit Food(const Map& map);

    /**
     * @brief Generates new food at a random position not occupied by the snake.
     * 
     * @param snake The snake whose body positions should be avoided
     * @param map The game map to constrain food within bounds
     */
    void generate(const Snake& snake, const Map& map);

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point The current food position
     */
    Point getPosition() const;

    /**
     * @brief Consumes the food, marking it as eaten.
     * 
     * This method is typically called when the snake head occupies the same
     * position as the food.
     */
    void consume();

    /**
     * @brief Checks if food is currently active (not consumed).
     * 
     * @return true if food is active, false otherwise
     */
    bool isActive() const;

 private:
    /// @brief The current position of the food
    Point position_;
    
    /// @brief Flag indicating whether the food is currently active
    bool active_;
    
    /// @brief Random number generator for food placement
    std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_