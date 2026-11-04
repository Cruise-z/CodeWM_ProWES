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
#include <cstdint>

/**
 * @brief Represents the game rules and state transitions.
 * 
 * This class encapsulates all the business logic for determining game state,
 * checking collisions, and managing game rules such as scoring and win/lose conditions.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules instance.
   */
  Rules();

  /**
   * @brief Checks if the snake has collided with itself.
   * 
   * A collision occurs when the snake's head occupies the same position as any
   * of its body segments.
   * 
   * @param snake Reference to the snake to check
   * @return true if collision detected, false otherwise
   */
  bool CheckSelfCollision(const Snake& snake) const;

  /**
   * @brief Checks if the snake has collided with the map boundaries.
   * 
   * @param snake Reference to the snake to check
   * @param map Reference to the game map
   * @return true if boundary collision detected, false otherwise
   */
  bool CheckBoundaryCollision(const Snake& snake, const Map& map) const;

  /**
   * @brief Checks if the snake has consumed the food.
   * 
   * This method determines if the snake's head is at the same position as the food.
   * 
   * @param snake Reference to the snake
   * @param food Reference to the food
   * @return true if food consumed, false otherwise
   */
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  /**
   * @brief Updates the game state based on current conditions.
   * 
   * This method should be called after each game tick to update scores,
   * handle game over conditions, and manage state transitions.
   * 
   * @param snake Reference to the snake
   * @param food Reference to the food
   * @param map Reference to the game map
   * @param score Reference to the current score to update
   * @param game_over Reference to the game over flag to update
   */
  void UpdateGameState(const Snake& snake, const Food& food, const Map& map,
                       int32_t& score, bool& game_over) const;

 private:
  /// Score increment for eating food
  static constexpr int32_t kScorePerFood = 10;
  
  /// Maximum score before winning (example value)
  static constexpr int32_t kWinningScore = 100;
};

#endif  // INCLUDE_RULES_H_