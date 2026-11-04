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

/**
 * @brief Food entity class.
 * 
 * This class manages the food generation, positioning, and consumption
 * within the game grid.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food as inactive and sets default properties.
     */
    Food();

    /**
     * @brief Generates food at the specified position.
     * 
     * Makes the food active and places it at the given position.
     * 
     * @param position The position where the food should be generated.
     */
    void generate(const Position& position);

    /**
     * @brief Consumes the food.
     * 
     * Marks the food as inactive, removing it from the game grid.
     */
    void consume();

    /**
     * @brief Checks if the food is currently active.
     * 
     * @return true if the food is active, false otherwise.
     */
    bool is_active() const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return The Position of the food, or an invalid position if inactive.
     */
    Position get_position() const;

 private:
    // Whether the food is currently active (visible and consumable)
    bool is_active_;
    
    // Position of the food on the game grid
    Position position_;
};

#endif  // INCLUDE_FOOD_H_