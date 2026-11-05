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

Rules::Rules()
    : is_running_(true) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first segment)
  auto head_position = snake.GetPosition().front();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from the second segment (index 1) to avoid comparing head with itself
  for (size_t i = 1; i < snake.GetPosition().size(); ++i) {
    if (snake.GetPosition()[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.GetPosition().front() == food.GetPosition();
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
    
    // Generate new food
    food->Generate();
  }
  
  return is_running_;
}