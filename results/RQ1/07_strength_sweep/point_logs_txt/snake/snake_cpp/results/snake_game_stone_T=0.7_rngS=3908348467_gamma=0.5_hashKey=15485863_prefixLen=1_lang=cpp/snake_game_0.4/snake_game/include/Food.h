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
     * @param map Reference to the game map to determine valid positions.
     */
    explicit Food(const Map& map);

    /**
     * @brief Generates new food at a random valid position.
     * 
     * This method places the food at a location that is not occupied
     * by the snake's body.
     * 
     * @param snake Reference to the snake to avoid placing food on it.
     * @param map Reference to the game map to ensure valid positioning.
     */
    void generate(const Snake& snake, const Map& map);

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * This method determines if the snake's head is currently at the same
     * position as the food.
     * 
     * @param snake Reference to the snake to check against food position.
     * @return true if the snake has consumed the food, false otherwise.
     */
    bool consume(const Snake& snake);

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point representing the food's position.
     */
    Point getPosition() const;

private:
    /// Position of the food on the game map
    Point position_;
    
    /// Random number generator for food placement
    std::mt19937 rng_;
    
    /// Random device for seeding the generator
    std::random_device rd_;
};

#endif  // INCLUDE_FOOD_H_