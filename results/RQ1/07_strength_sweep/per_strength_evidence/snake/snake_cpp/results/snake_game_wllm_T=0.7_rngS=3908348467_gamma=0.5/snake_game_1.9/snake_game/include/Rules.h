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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include "Snake.h"
#include "Map.h"
#include <cstdint>

/**
 * @brief Encapsulates the game rules and state transition logic.
 * 
 * This class implements all the core game rules including collision detection,
 * food consumption checks, and game state management. It serves as the rule engine
 * that governs how the game progresses.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with the map boundaries or itself.
     * 
     * This method determines whether the snake's head position is outside the
     * valid map boundaries or intersects with its own body.
     * 
     * @param snake The snake entity to check for collisions.
     * @param map The game map against which to check collisions.
     * @return True if a collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * This method determines whether the snake's head position matches the
     * food's position, indicating successful consumption.
     * 
     * @param snake The snake entity to check for food consumption.
     * @param food The food item to check against.
     * @return True if the food was consumed, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method applies all necessary state transitions such as growing
     * the snake when food is consumed or ending the game when collisions occur.
     * 
     * @param snake The snake entity whose state needs updating.
     * @param food The food item whose state might change.
     * @param map The game map (used for boundary checks).
     * @param game_over Reference to a boolean that will be set to true if the game should end.
     * @return True if the game state was updated successfully, false if the game should end.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const;

private:
    /** @brief Flag indicating whether the game is currently over */
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_