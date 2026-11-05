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
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules with default settings.
 */
Rules::Rules() {}

/**
 * @brief Check for collisions between snake and boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with
 * its own body segments.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check boundary collision
  Point head_pos = snake.GetPosition();
  if (!map.IsWithinBounds(head_pos)) {
    return true;
  }
  
  // In a more complex implementation, we would check for self-collision
  // For now, we assume no self-collision as snake is simplified to single point
  return false;
}

/**
 * @brief Check if the snake has consumed the food.
 * 
 * Determines if the snake's head is currently at the same position as the food.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  Point snake_head = snake.GetPosition();
  Point food_pos = food.GetPosition();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * Evaluates the current game state and returns the next state. This method
 * should be called after each game tick to determine if the game should
 * continue or end.
 * 
 * @param snake The current snake state.
 * @param food The current food state.
 * @param map The current map state.
 * @return GameState The updated game state.
 */
GameState Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map) const {
  // Check for collisions first
  if (CheckCollision(snake, map)) {
    return GameState::GAME_OVER;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // In a more complex implementation, we might check for win condition here
    // For now, we just continue the game
    return GameState::RUNNING;
  }
  
  // No special conditions met, continue running
  return GameState::RUNNING;
}