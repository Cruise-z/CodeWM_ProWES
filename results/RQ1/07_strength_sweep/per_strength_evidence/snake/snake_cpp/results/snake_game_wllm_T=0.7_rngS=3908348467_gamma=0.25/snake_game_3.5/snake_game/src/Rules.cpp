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

bool Rules::CheckCollision(const Position& head_position, const Map& map) const {
  // Check if the head position is outside the map boundaries
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // In this simple implementation, we don't check for self-collision
  // Self-collision would require checking if the head position 
  // matches any other body segment position
  return false;
}

bool Rules::CheckFoodConsumption(const Position& snake_head, const Food& food) const {
  // Check if food is available and if the snake head is at the same position as the food
  if (food.IsAvailable() && snake_head.x == food.GetPosition().x && 
      snake_head.y == food.GetPosition().y) {
    return true;
  }
  return false;
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(snake.GetHeadPosition(), map)) {
    // Collision handling would go here in a more complex implementation
    // For now, we just return as the game loop handles termination
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake.GetHeadPosition(), food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
  }
}