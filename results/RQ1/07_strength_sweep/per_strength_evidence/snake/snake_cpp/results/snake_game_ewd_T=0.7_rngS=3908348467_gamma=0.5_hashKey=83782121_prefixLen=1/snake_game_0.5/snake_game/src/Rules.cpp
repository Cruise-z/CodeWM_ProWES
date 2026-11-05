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
Rules::Rules() : game_running_(true) {}

/**
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * Determines if the snake's head position is outside the map boundaries
 * or if it has collided with its own body.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  const auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.IsSelfCollided();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food's position.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  const auto head_position = snake.GetHeadPosition();
  const auto food_position = food.GetPosition();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules such as growing the snake when food is consumed
 * and generating new food when needed.
 * 
 * @param snake The snake whose state needs to be updated
 * @param food The food whose state needs to be updated
 * @param map The game map (used for boundary checks)
 */
void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the current food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
  
  // Check for collisions to determine if game should continue
  if (CheckCollision(*snake, map)) {
    game_running_ = false;
  }
}