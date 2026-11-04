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
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state,
 * checking collisions, and handling food consumption. It acts as the decision
 * maker for the game's progression and determines when the game should end.
 */
class Rules {
public:
    /**
     * @brief Constructs a new Rules instance.
     * 
     * Initializes the rules engine with default settings. The rules engine
     * does not maintain state about the game, but rather makes decisions
     * based on the current state of the game components passed to its methods.
     */
    Rules();

    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * Determines if the snake's head position is invalid due to collision
     * with its own body or with the edges of the game map.
     * 
     * @param snake The current snake state
     * @param map The game map boundaries
     * @return bool True if a collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines if the snake's head position matches the food's position,
     * indicating that food has been consumed.
     * 
     * @param snake The current snake state
     * @param food The current food state
     * @return bool True if food was consumed, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies game rules to determine the next state of the game. This includes
     * checking for collisions, food consumption, and potentially ending the game.
     * 
     * @param snake Reference to the snake that may need to grow
     * @param food Reference to the food that may need to be consumed
     * @param map The game map for boundary checking
     * @return bool True if the game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map);

private:
    /** @brief Flag indicating whether the game is currently over */
    bool game_over_;
};

#endif  // INCLUDE_RULES_H_