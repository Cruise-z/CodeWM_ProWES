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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() : is_running_(true) {
  // Initialize rules with game running flag set to true
}

bool Rules::CheckCollision(
    const std::vector<std::pair<int, int>>& snake_position,
    const Map& map) const {
  // Check if snake has collided with itself
  // Iterate through all segments except the head
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position.front() == snake_position[i]) {
      return true;  // Collision with self
    }
  }
  
  // Check if snake has collided with boundaries
  return !map.IsValidPosition(snake_position.front());
}

bool Rules::CheckFoodConsumption(
    const std::pair<int, int>& snake_head_position,
    const std::pair<int, int>& food_position) const {
  // Check if snake head position matches food position
  return snake_head_position == food_position;
}

bool Rules::UpdateGameState(
    Snake& snake,
    Food& food,
    const Map& map) const {
  // Check for collisions
  if (CheckCollision(snake.GetPosition(), map)) {
    is_running_ = false;
    return false;  // Game over due to collision
  }
  
  // Check if food is consumed
  if (food.IsAvailable() && 
      CheckFoodConsumption(snake.GetPosition().front(), food.GetPosition())) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate();
  }
  
  // Game continues
  return is_running_;
}