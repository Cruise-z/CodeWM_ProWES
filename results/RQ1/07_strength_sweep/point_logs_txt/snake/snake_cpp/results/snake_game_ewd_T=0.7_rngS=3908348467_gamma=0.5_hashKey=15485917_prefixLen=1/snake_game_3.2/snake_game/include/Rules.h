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

/**
 * @brief Implements the game rules and state transitions for the Snake game
 * 
 * This class contains all the business logic for determining game state
 * transitions, including collision detection, food consumption, and game over
 * conditions.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with the map boundaries
     * @param snake The snake to check
     * @param map The game map
     * @return True if collision with boundaries occurred, false otherwise
     */
    bool checkCollision(const Snake& snake, const Map& map) const;
    
    /**
     * @brief Checks if the snake has consumed food
     * @param snake The snake to check
     * @param food The food item to check
     * @return True if snake head position matches food position, false otherwise
     */
    bool checkFoodConsumption(const Snake& snake, const Food& food) const;
    
    /**
     * @brief Checks if the snake has collided with itself
     * @param snake The snake to check
     * @return True if self-collision occurred, false otherwise
     */
    bool checkSelfCollision(const Snake& snake) const;
    
    /**
     * @brief Updates the game state based on current conditions
     * @param snake The snake in the game
     * @param food The food item in the game
     * @param map The game map
     * @return True if game should continue, false if game over
     */
    bool updateGameState(Snake& snake, Food& food, const Map& map);

 private:
    /// @brief Maximum allowed snake length before game ends (optional feature)
    static constexpr size_t kMaxSnakeLength = 100;
};

#endif  // INCLUDE_RULES_H_