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

/**
 * @brief Game rules and state transition engine
 * 
 * This class encapsulates all game rules including collision detection,
 * food consumption checks, and game state management logic.
 */
class Rules {
 public:
    /**
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake The snake to check for collisions
     * @param map The game map to check boundaries against
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed food.
     * 
     * @param snake The snake to check
     * @param food The food to check against
     * @return true if snake head occupies food position, false otherwise
     */
    bool check_food_consumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method orchestrates the application of game rules and determines
     * if the game should continue or end.
     * 
     * @param snake The snake whose state may change
     * @param food The food whose state may change
     * @param map The game map for boundary checks
     * @return true if game should continue, false if game over
     */
    bool update_game_state(Snake& snake, Food& food, const Map& map) const;

 private:
    /// @brief Maximum allowed snake length before game ends (optional rule)
    static constexpr std::uint32_t kMaxSnakeLength = 100;
};

#endif  // INCLUDE_RULES_H_