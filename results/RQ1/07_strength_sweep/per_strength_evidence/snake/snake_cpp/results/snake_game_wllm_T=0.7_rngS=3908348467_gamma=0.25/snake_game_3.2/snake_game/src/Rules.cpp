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

bool Rules::CheckCollision(Position head_position, const Map& map) const {
  // Check boundary collision
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check self collision (body collision)
  // This is handled by the CheckBodyCollision helper method
  return CheckBodyCollision(head_position, snake_);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food exists
  if (!food.Exists()) {
    return false;
  }
  
  // Get snake head position
  Position head_position = snake.GetHeadPosition();
  
  // Get food position
  Position food_position = food.GetPosition();
  
  // Check if head position matches food position
  return (head_position.x == food_position.x && 
          head_position.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collisions
  Position head_position = snake.GetHeadPosition();
  if (CheckCollision(head_position, map)) {
    // Handle collision - game over logic would go here
    // For now, we just return as this is just a rule checker
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
  }
}

bool Rules::CheckBodyCollision(Position head_position, const Snake& snake) const {
  // Get all snake positions
  std::vector<Position> snake_positions = snake.GetPositions();
  
  // Iterate through snake positions starting from the second segment
  // (skip the head which is at index 0)
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (snake_positions[i].x == head_position.x && 
        snake_positions[i].y == head_position.y) {
      return true;
    }
  }
  
  return false;
}