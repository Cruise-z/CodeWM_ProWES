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

Rules::Rules() {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  const std::vector<Position> body = snake.GetBody();
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (head == body[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is available and snake's head is at the same position as food
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position head = snake.GetHeadPosition();
  Position food_pos = food.GetPosition();
  
  return (head == food_pos);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check if snake has collided
  if (CheckCollision(snake, map)) {
    // In a more complex implementation, we might want to signal game over here
    // For now, we'll just return as the main game loop handles the game over condition
    return;
  }
  
  // Check if food has been consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate();
  }
}