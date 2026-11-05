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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Implements the game rules and state transitions.
 * 
 * The Rules class manages all game logic including collision detection,
 * food consumption handling, and game state updates.
 */
class Rules {
 public:
  /// Type alias for a coordinate pair (x, y)
  using Position = std::pair<int, int>;

  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules engine with a reference to the game map.
   * 
   * @param map The game map used for boundary checks and position validation
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with itself or the map boundaries.
   * 
   * Determines if the snake's head position is invalid due to self-collision
   * or going out of map bounds.
   * 
   * @param snake The snake to check for collisions
   * @return true if a collision occurred, false otherwise
   */
  bool checkCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption
   * @param food The food item to check against
   * @return true if food was consumed, false otherwise
   */
  bool checkFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game logic such as growing the snake when food is consumed
   * and generating new food after consumption.
   * 
   * @param snake The snake whose state may change
   * @param food The food whose state may change
   * @param map The game map used for validation
   */
  void updateGameState(Snake& snake, Food& food, const Map& map);

 private:
  /// Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_