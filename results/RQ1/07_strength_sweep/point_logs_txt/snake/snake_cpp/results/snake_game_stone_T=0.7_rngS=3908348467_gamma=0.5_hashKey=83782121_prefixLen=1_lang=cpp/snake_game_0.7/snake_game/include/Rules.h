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

#include <utility>

class Snake;
class Food;
class Map;

/**
 * @brief Implements game rules and state transitions.
 * 
 * The Rules class contains all the logic for determining game state,
 * checking collisions, and handling food consumption. It acts as the
 * decision maker for the game's core mechanics.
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
     * @brief Checks if the snake has collided with itself or the map boundaries.
     * 
     * @param snake Reference to the snake object to check.
     * @param map Reference to the map object to check against.
     * @return bool True if collision occurred, false otherwise.
     */
    bool CheckCollision(const Snake& snake, const Map& map) const;

    /**
     * @brief Checks if the snake has consumed the food.
     * 
     * @param snake Reference to the snake object to check.
     * @param food Reference to the food object to check against.
     * @return bool True if food was consumed, false otherwise.
     */
    bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

    /**
     * @brief Updates the game state based on current conditions.
     * 
     * This method should be called after each game tick to update
     * the overall game state according to the defined rules.
     * 
     * @param snake Reference to the snake object to update.
     * @param food Reference to the food object to update.
     * @param map Reference to the map object to update.
     * @return bool True if game should continue, false if game over.
     */
    bool UpdateGameState(Snake& snake, Food& food, const Map& map);

private:
    // Flag indicating if the game is currently running
    bool is_running_;
};

#endif  // INCLUDE_RULES_H_