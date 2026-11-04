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
#include "Snake.h"
#include <cstdint>

/**
 * @brief Food entity class.
 * 
 * This class represents the food in the game, handling its generation
 * and consumption.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with default properties.
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * This method places food at a position that is not occupied by the snake.
     * 
     * @param map Reference to the game map
     * @return Point where food was generated
     */
    Point generate(const Map& map);

    /**
     * @brief Consumes food at the specified position.
     * 
     * Marks the food at the given position as consumed.
     * 
     * @param position Position of the food to consume
     * @return True if food was successfully consumed, false otherwise
     */
    bool consume(const Point& position);

private:
    /// Position of the current food item
    Point position_;
    
    /// Flag indicating whether food is currently active
    bool is_active_;
};

#endif  // INCLUDE_FOOD_H_