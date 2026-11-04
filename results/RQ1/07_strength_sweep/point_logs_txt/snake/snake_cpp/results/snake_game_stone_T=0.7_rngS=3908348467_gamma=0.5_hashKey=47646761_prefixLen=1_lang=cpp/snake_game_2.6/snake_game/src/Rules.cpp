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

Rules::Rules() : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition()[0];
  
  // Check if head is outside map bounds
  if (!map.IsWithinBounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Start from index 1 to avoid checking head against itself
  for (size_t i = 1; i < snake.GetPosition().size(); ++i) {
    if (snake.GetPosition()[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition()[0];
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if head position matches food position
  return head_position == food_position;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    return false;  // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Increase score
    score_++;
    
    // Generate new food
    food->Generate();
  }
  
  // Move the snake
  // Note: In a more complex implementation, this might be handled differently
  // For now, we'll assume the caller handles movement
  // This method just updates game state based on current conditions
  
  return true;  // Continue game
}