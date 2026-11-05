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
 * @brief Manages game rules and state transitions.
 * 
 * The Rules class encapsulates all the game logic related to
 * collision detection, food consumption, and game state updates.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules manager with a reference to the game map.
   * 
   * @param map The game map on which the rules will be applied.
   */
  explicit Rules(const Map& map);

  /**
   * @brief Checks if the snake has collided with anything.
   * 
   * Determines if the snake's head has collided with the map boundaries
   * or with any part of its own body.
   * 
   * @param snake The snake to check for collisions.
   * @return true if a collision occurred, false otherwise.
   */
  bool CheckCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * Determines if the snake's head position matches the food position.
   * 
   * @param snake The snake to check for food consumption.
   * @param food The food item to check against.
   * @return true if the snake has consumed the food, false otherwise.
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * Applies game logic such as growing the snake when food is consumed
   * and generating new food after consumption.
   * 
   * @param snake The snake whose state needs to be updated.
   * @param food The food item whose state needs to be updated.
   */
  void UpdateGameState(Snake& snake, Food& food) const;

 private:
  /// Reference to the game map for boundary checks
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_