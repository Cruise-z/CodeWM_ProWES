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
 * The Rules class contains all the business logic for the snake game,
 * including collision detection, food consumption checks, and game state
 * management. It ensures that the game follows the defined rules and
 * transitions between valid states.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * Initializes the rules with references to the game components
   * needed for rule enforcement.
   * 
   * @param snake Reference to the snake object
   * @param food Reference to the food object
   * @param map Reference to the game map
   */
  Rules(const Snake& snake, const Food& food, const Map& map);

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * This method determines if the snake has collided with the game map
   * boundaries or with its own body segments.
   * 
   * @return bool True if a collision occurred, false otherwise
   */
  bool CheckCollision() const;

  /**
   * @brief Checks if the snake has consumed food.
   * 
   * This method verifies if the snake's head is at the same position
   * as the food item.
   * 
   * @return bool True if food was consumed, false otherwise
   */
  bool CheckFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the game state transitions, such as growing
   * the snake when food is consumed or ending the game when a collision occurs.
   */
  void UpdateGameState();

 private:
  // References to game components
  const Snake& snake_;
  const Food& food_;
  const Map& map_;
};

#endif  // INCLUDE_RULES_H_