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
#include <stdexcept>

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside the map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Iterate through all body segments except the head
  std::vector<Position> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (head.x == body[i].x && head.y == body[i].y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get the food position (in a real implementation, this would be stored)
  // For now, we'll assume the food position is available via some mechanism
  // Since we don't have direct access to food position in this interface,
  // we'll simulate a basic check based on typical game mechanics
  
  // This is a simplified version - in a real game, we'd store the food position
  // and compare it directly with the snake's head position
  // For testing purposes, we'll assume the food is consumed when snake moves to it
  // This is just a placeholder for the actual implementation
  
  // Placeholder logic for demonstration - in a real game this would be more complex
  // and would depend on how food position is managed
  return false; // Simplified for now
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over due to collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Consume the food
    food.Consume();
    
    // Grow the snake
    snake.Grow();
    
    // Generate new food
    food.Generate();
  }
  
  // Check win condition (optional)
  if (snake.GetBody().size() >= kMaxSnakeLength) {
    return false; // Game over due to win condition
  }
  
  return true; // Continue game
}