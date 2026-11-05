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

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check for boundary collision first
  if (CheckBoundaryCollision(snake, map)) {
    return true;
  }
  
  // Check for self collision
  if (CheckSelfCollision(snake)) {
    return true;
  }
  
  // No collision detected
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If no food is available, return false immediately
  if (!food.IsAvailable()) {
    return false;
  }
  
  // Get the snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Get the food position
  Position food_position = food.GetPosition();
  
  // Check if head position matches food position
  return (head_position.x == food_position.x && 
          head_position.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // In this simple implementation, we don't need to do anything here
  // All game state updates happen in the main game loop
  // This function exists to allow future expansion of game state management
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  // Check if the snake's head collides with any of its body segments
  return snake.HasCollisionWithSelf();
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Check if the head position is within the map boundaries
  return !map.IsValidPosition(head_position);
}