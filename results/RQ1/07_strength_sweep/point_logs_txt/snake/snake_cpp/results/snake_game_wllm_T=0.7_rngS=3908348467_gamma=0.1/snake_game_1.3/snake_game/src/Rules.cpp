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

Rules::Rules()
    : score_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto positions = snake.GetPositions();
  // Skip the first element (head) when checking for collisions
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i].first == head.first && positions[i].second == head.second) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not active, it cannot be consumed
  if (!food.IsActive()) {
    return false;
  }
  
  // Get the snake's head position
  auto head = snake.GetHeadPosition();
  
  // Get the food's position
  auto food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.first == food_pos.first && head.second == food_pos.second);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collision
  if (CheckCollision(snake, map)) {
    return false; // Game over
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Mark food as consumed
    food.Consume();
    
    // Increase score
    score++;
    
    // Generate new food at a valid position
    // Find a position that's not occupied by the snake
    std::vector<std::pair<int, int>> snake_positions = snake.GetPositions();
    int max_x = map.GetWidth() - 1;
    int max_y = map.GetHeight() - 1;
    
    bool valid_position_found = false;
    int new_x, new_y;
    
    // Simple approach: keep generating until we find a valid position
    // In a more complex implementation, we might want to optimize this
    while (!valid_position_found) {
      // Generate new food position
      food.Generate(max_x, max_y);
      
      // Check if generated position is valid (not occupied by snake)
      auto new_pos = food.GetPosition();
      new_x = new_pos.first;
      new_y = new_pos.second;
      
      valid_position_found = map.IsValidPosition(new_x, new_y, snake_positions);
    }
  }
  
  // Game continues
  return true;
}