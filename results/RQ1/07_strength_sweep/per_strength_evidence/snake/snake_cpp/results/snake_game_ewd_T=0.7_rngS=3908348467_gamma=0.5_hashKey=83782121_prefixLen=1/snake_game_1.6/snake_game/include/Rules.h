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

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class contains all the business logic for determining game state
 * transitions, collision detection, and food consumption handling. It serves
 * as the decision-making component of the game, enforcing the rules that govern
 * how the game behaves.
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
     * @brief Checks for collisions between the snake and game boundaries or itself.
     * 
     * Determines whether the snake has collided with the map boundaries or with
     * its own body, ending the game if a collision occurs.
     * 
     * @return bool True if a collision occurred, false otherwise
     */
    bool checkCollision() const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * Determines whether the snake's head position matches the food position,
     * indicating that food has been consumed.
     * 
     * @return bool True if food has been consumed, false otherwise
     */
    bool checkFoodConsumption() const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * Applies the appropriate game state changes, such as growing the snake
     * when food is consumed or ending the game when a collision occurs.
     */
    void updateGameState();

private:
    // Placeholder for any internal state needed for rule enforcement
    // Currently, this class relies on external components for state information
};

#endif  // INCLUDE_RULES_H_