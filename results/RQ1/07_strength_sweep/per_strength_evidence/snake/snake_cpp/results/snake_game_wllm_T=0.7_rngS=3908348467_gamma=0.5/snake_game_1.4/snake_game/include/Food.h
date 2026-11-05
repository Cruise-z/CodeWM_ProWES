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
 * and consumption mechanics.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Destroy the Food object.
     */
    ~Food() = default;

    /**
     * @brief Generate food at a random valid position.
     * 
     * Places the food at a random position on the map that does not
     * overlap with the snake's body.
     */
    void Generate();

    /**
     * @brief Consume the food.
     * 
     * Marks the food as consumed. After consumption, the food should be
     * regenerated at a new position.
     */
    void Consume();

    /**
     * @brief Get the current position of the food.
     * 
     * @return Position The current position of the food.
     */
    Position GetPosition() const;

    /**
     * @brief Check if food is currently consumed.
     * 
     * @return true if the food has been consumed, false otherwise.
     */
    bool IsConsumed() const;

private:
    /// @brief The current position of the food
    Position position_;
    
    /// @brief Flag indicating whether the food is currently consumed
    bool consumed_;
    
    /// @brief Random number generator for food placement
    std::mt19937 rng_;
    
    /// @brief Uniform distribution for generating random positions
    std::uniform_int_distribution<int32_t> dist_x_;
    std::uniform_int_distribution<int32_t> dist_y_;
};

#endif  // INCLUDE_FOOD_H_