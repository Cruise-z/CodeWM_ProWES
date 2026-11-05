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
 * Initializes the rules with default settings for game play.
 */
Rules::Rules() : is_game_active_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid, which
 * could be due to hitting the boundary or colliding with its own body.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_pos = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head_pos[0], head_pos[1])) {
    return true;
  }
  
  // Check if head collides with body (skip the head itself)
  auto body = snake.GetBody(); // Assuming Snake has GetBody() method
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i][0] == head_pos[0] && body[i][1] == head_pos[1]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head is currently occupying the same position
 * as the food item.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food item to check against.
 * @return bool True if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Only check if food is available
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get positions
  auto snake_head = snake.GetHeadPosition();
  auto food_pos = food.GetPosition();
  
  // Check if positions match
  return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the appropriate game state changes, such as making
 * the snake grow when food is consumed or ending the game if a collision occurs.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food item whose state needs to be updated.
 * @param map The game map used for validation.
 * @return bool True if the game should continue, false if it's over.
 */
bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions first
  if (CheckCollision(*snake, map)) {
    is_game_active_ = false;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
  }
  
  return is_game_active_;
}