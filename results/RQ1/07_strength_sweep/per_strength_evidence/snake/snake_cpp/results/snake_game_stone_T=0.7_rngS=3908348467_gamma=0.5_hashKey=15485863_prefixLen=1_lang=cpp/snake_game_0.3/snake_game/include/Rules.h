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
#include "Food.h"
#include "Map.h"
#include <utility>

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state updates.
 * It acts as the decision maker for the game flow.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules with references to the game components
     * needed to enforce game rules.
     */
    Rules();

    /**
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines if the snake has collided with the map boundaries or with its own body.
     * 
     * @param snake Reference to the snake object to check.
     * @param map Reference to the map object to check against.
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head is currently at the same position as the food.
     * 
     * @param snake Reference to the snake object to check.
     * @param food Reference to the food object to check against.
     * @return true if food has been consumed, false otherwise.
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the appropriate game logic based on whether food was consumed
     * and if any collisions occurred. This method should be called after
     * moving the snake and before rendering the next frame.
     * 
     * @param snake Reference to the snake object to update.
     * @param food Reference to the food object to update.
     * @param map Reference to the map object to validate against.
     * @return true if the game should continue, false if game over.
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Flag to track if game is over
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_