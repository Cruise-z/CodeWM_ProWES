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
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
  // No initialization required for current implementation
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * either hitting its own body or going out of map bounds.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Point head_position = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPoint(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  std::vector<Point> body = snake.GetBody();
  
  // Skip the head (first element) when checking for collisions with body
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head is currently at the same position
 * as the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, no consumption can happen
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position and food position
  Point head_position = snake.GetHeadPosition();
  Point food_position = food.GetPosition();
  
  // Check if they are at the same position
  return (head_position == food_position);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake when
 * food is consumed and setting game over conditions when collisions occur.
 * 
 * @param snake The snake whose state may change.
 * @param food The food whose state may change.
 * @param map The game map (used for boundary checks).
 * @param game_over Reference to a boolean flag indicating if the game is over.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // Check for collision and set game over if needed
  if (CheckCollision(snake, map)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map);
  }
}