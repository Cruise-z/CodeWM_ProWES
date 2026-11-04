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
 * @brief Game rules and state transition manager.
 * 
 * This class encapsulates all the game rules, including collision detection,
 * food consumption logic, and game state management.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   * 
   * @param map Reference to the game map
   * @param snake Reference to the snake entity
   * @param food Reference to the food entity
   */
  Rules(const Map& map, const Snake& snake, const Food& food);

  /**
   * @brief Checks for collisions between the snake and game boundaries or itself.
   * 
   * @return True if collision detected, false otherwise
   */
  bool checkCollision() const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * @return True if food was consumed, false otherwise
   */
  bool checkFoodConsumption() const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method handles the logic for growing the snake when food is consumed
   * and checking for game over conditions.
   */
  void updateGameState();

 private:
  // References to game components
  const Map& map_;
  const Snake& snake_;
  const Food& food_;
};

#endif  // INCLUDE_RULES_H_