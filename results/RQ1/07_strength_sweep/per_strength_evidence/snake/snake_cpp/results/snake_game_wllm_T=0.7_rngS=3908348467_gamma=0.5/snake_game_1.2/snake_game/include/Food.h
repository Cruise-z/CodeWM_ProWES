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
#include <cstdint>

/**
 * @brief Food entity class.
 * 
 * This class represents the food item in the game, handling its generation
 * and consumption. Food can only be consumed once and then needs to be
 * regenerated.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param position Initial position of the food
     */
    explicit Food(const Position& position);

    /**
     * @brief Generates new food at a random position.
     * 
     * This method places food at a new random location on the game map,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param snake Reference to the snake to avoid overlapping positions
     * @param map Reference to the game map for boundary checks
     */
    void Generate(const Snake& snake, const Map& map);

    /**
     * @brief Consumes the food if it exists.
     * 
     * Marks the food as consumed and returns true if consumption was successful.
     * Once consumed, the food must be regenerated before it can be consumed again.
     * 
     * @return True if food was successfully consumed, false if already consumed
     */
    bool Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Position of the food
     */
    Position GetPosition() const;

    /**
     * @brief Checks if the food is currently available for consumption.
     * 
     * @return True if food is available, false if already consumed
     */
    bool IsAvailable() const;

private:
    /// @brief Position of the food on the game grid
    Position position_;
    
    /// @brief Flag indicating whether the food is currently available
    bool is_available_;
};

#endif  // INCLUDE_FOOD_H_