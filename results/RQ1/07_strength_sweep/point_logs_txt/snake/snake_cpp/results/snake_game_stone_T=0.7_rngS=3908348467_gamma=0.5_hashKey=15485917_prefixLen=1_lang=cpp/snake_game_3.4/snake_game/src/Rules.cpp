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

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * @param map The game map to enforce boundaries on.
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake) const {
  // Check boundary collision
  const auto head_position = snake.GetHeadPosition();
  if (!map_.IsWithinBounds(head_position)) {
    return true;
  }

  // Check self collision
  const auto snake_positions = snake.GetPositions();
  // Find the head position in the list of all positions
  const auto head_iter = std::find(snake_positions.begin(), snake_positions.end(), head_position);
  // If the head position is found and it's not the first element (head),
  // then we have a self-collision
  if (head_iter != snake_positions.end() && 
      std::distance(snake_positions.begin(), head_iter) > 0) {
    return true;
  }

  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return bool True if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  const auto head_position = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end
 * based on collision and food consumption events.
 * 
 * @param snake The snake in the game.
 * @param food The food in the game.
 * @param game_over Reference to a boolean that will be set to true if the game should end.
 * @return bool True if the game state was updated, false otherwise.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, bool& game_over) const {
  // Check for collision
  if (CheckCollision(snake)) {
    game_over = true;
    return true;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Mark food as consumed
    food.Consume();
    return true;
  }
  
  return false;
}