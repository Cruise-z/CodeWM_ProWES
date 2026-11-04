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

#include "Point.h"
#include "Map.h"

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random valid positions
 * and to mark food as consumed when the snake eats it.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position. The actual position
     * should be set by calling Generate() method.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * This method generates a new food position that is not occupied
     * by the snake or any other obstacle.
     * 
     * @param map The game map to generate food on
     * @return Point The coordinates where the food was generated
     */
    Point Generate(const Map& map);

    /**
     * @brief Consumes the food at the current position.
     * 
     * Marks the food as consumed. After calling this method, the food
     * should be regenerated before the next game tick.
     */
    void Consume();

    /**
     * @brief Checks if the food is currently available.
     * 
     * @return true if the food is available, false otherwise
     */
    bool IsAvailable() const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point The coordinates of the food
     */
    Point GetPosition() const;

 private:
    /** @brief The current position of the food. */
    Point position_;
    
    /** @brief Flag indicating whether the food is currently available. */
    bool is_available_;
};

#endif  // INCLUDE_FOOD_H_