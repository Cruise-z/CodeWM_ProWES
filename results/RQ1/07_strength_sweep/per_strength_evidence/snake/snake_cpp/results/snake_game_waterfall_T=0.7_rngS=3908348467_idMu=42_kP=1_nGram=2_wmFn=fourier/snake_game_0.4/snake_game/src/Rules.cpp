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

Rules::Rules() {
  // Constructor implementation
}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head_position = snake.GetHeadPosition();
  
  // Check if head position is outside map boundaries
  if (!map.IsValidPosition(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  const std::vector<Position>& body = snake.GetBody();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head_position.x && body[i].y == head_position.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  Position head_position = snake.GetHeadPosition();
  Position food_position = food.GetPosition();
  
  return (head_position.x == food_position.x && 
          head_position.y == food_position.y);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over due to collision
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate();
  }
  
  // Check if snake reached maximum length
  if (snake.GetBody().size() > kMaxSnakeLength) {
    return false; // Game over due to max length
  }
  
  // Continue game
  return true;
}