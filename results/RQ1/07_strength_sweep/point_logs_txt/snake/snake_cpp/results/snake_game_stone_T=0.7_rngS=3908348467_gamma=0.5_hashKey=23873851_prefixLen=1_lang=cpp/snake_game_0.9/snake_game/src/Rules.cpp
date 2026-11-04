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
Rules::Rules() : is_game_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  if (!map.IsWithinBounds(snake.GetHeadPosition())) {
    return true;
  }
  
  // Check if snake head collides with any body segment
  auto head_position = snake.GetHeadPosition();
  auto body = snake.GetBody();  // This method needs to be added to Snake class
  
  // Skip the head when checking for collisions with body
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
 * @param snake The snake to check
 * @param food The food to check
 * @return bool True if the snake's head is at the same position as the food, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (food.IsConsumed()) {
    return false;
  }
  
  return snake.GetHeadPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake when food is eaten
 * and checking for game over conditions.
 * 
 * @param snake The snake whose state needs to be updated
 * @param food The food whose state needs to be updated
 * @param map The game map (used for boundary checks)
 * @return bool True if the game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    is_game_running_ = false;
    return false;
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    food.Consume();
    
    // Generate new food
    food.Generate();
  }
  
  return is_game_running_;
}