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
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map bounds
  if (!map.IsWithinBounds(snake.GetHeadPosition())) {
    return true;
  }
  
  // Check if snake collides with itself
  // Get the head position
  const auto head_position = snake.GetHeadPosition();
  
  // Iterate through snake body segments (excluding head)
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetHeadPosition() == snake.GetHeadPosition()) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return bool True if the snake's head position matches the food position, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  return snake.GetHeadPosition() == food.GetPosition();
}

/**
 * @brief Updates the game state based on the current conditions.
 * 
 * This method applies the rules to update the game state, such as
 * making the snake grow when food is consumed.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map (used for boundary checks).
 * @return bool True if the game should continue, false if it should end.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Consume the food
    food->Consume();
    
    // Make the snake grow
    snake->Grow();
    
    // Generate new food
    food->Generate();
  }
  
  return is_running_;
}