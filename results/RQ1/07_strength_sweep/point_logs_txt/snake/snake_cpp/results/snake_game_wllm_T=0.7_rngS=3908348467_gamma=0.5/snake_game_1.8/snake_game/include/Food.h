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
     * Initializes the food generator with a random number generator.
     */
    Food();

    /**
     * @brief Generates food at a random position on the map.
     * 
     * The generated position is guaranteed to not overlap with the snake's body.
     * 
     * @param map_size Size of the game map (width, height)
     * @return Point representing the generated food position
     */
    Point Generate(const Point& map_size);

    /**
     * @brief Consumes the food at the given position.
     * 
     * This method is called when the snake eats the food.
     * 
     * @param position Position of the food to consume
     * @return true if food was consumed, false otherwise
     */
    bool Consume(const Point& position);

    /**
     * @brief Gets the current food position.
     * 
     * @return Point representing the current food position, or invalid point if no food
     */
    Point GetPosition() const;

private:
    // Current food position
    Point position_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
    
    // Flag indicating whether food is currently active
    bool is_active_;
};

#endif  // INCLUDE_FOOD_H_