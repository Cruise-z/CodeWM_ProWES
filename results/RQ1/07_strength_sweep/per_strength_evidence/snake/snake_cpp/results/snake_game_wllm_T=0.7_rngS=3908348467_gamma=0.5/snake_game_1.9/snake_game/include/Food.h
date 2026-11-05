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

#include "Map.h"
#include <vector>
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * This class encapsulates the food's position and behavior including
 * generation at random locations and consumption by the snake.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * This method places food at a random location that is not occupied
     * by the snake's body.
     * 
     * @param map The game map where food should be generated.
     * @return A pair containing the x and y coordinates of the generated food.
     */
    std::pair<std::int32_t, std::int32_t> Generate(const Map& map);

    /**
     * @brief Checks if the food has been consumed by the snake.
     * 
     * This method determines whether the snake's head position matches
     * the food's position, indicating consumption.
     * 
     * @param snake_position The current position of the snake's head.
     * @return True if the food was consumed, false otherwise.
     */
    bool Consume(const std::vector<std::int32_t>& snake_position);

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A pair containing the x and y coordinates of the food.
     */
    std::pair<std::int32_t, std::int32_t> GetPosition() const;

private:
    /** @brief The current position of the food */
    std::pair<std::int32_t, std::int32_t> position_;
    
    /** @brief Random number generator for food placement */
    mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_