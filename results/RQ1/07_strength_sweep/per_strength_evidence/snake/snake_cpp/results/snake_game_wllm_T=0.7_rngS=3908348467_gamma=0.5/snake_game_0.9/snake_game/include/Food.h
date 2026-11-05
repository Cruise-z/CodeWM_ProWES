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
 * @brief Food entity class.
 * 
 * This class represents the food in the game, managing its position
 * and consumption behavior.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a specified position.
     * 
     * @param position The initial position of the food
     */
    explicit Food(const Point& position);

    /**
     * @brief Generates new food at a random position.
     * 
     * Creates food at a random location within the game map boundaries,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param map The game map to generate food within
     * @param snake The snake to avoid overlapping with
     */
    void Generate(const Map& map, const Snake& snake);

    /**
     * @brief Consumes the food.
     * 
     * Marks the food as consumed and returns whether the operation was successful.
     * Once consumed, the food cannot be consumed again.
     * 
     * @return bool True if food was successfully consumed, false otherwise
     */
    bool Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    Point GetPosition() const;

    /**
     * @brief Checks if the food is currently available.
     * 
     * @return bool True if the food hasn't been consumed yet, false otherwise
     */
    bool IsAvailable() const;

private:
    /** @brief The food's position */
    Point position_;
    
    /** @brief Whether the food is currently available for consumption */
    bool available_;
    
    /** @brief Random number generator for food placement */
    static std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_