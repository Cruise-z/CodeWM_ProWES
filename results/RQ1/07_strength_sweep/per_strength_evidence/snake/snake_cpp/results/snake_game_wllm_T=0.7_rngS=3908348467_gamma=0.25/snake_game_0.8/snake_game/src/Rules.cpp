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

Rules::Rules()
    : move_count_(0) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Check if head is outside map boundaries
  if (!map.IsWithinBounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  std::vector<Position> positions = snake.GetPositions();
  // Skip the first element (head) when checking for collisions
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i].x == head.x && positions[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, it cannot be consumed again
  if (food.IsConsumed()) {
    return false;
  }
  
  // Get the snake's head position
  Position head = snake.GetHeadPosition();
  
  // Get food position
  Position food_pos = food.GetPosition();
  
  // Check if head position matches food position
  return (head.x == food_pos.x && head.y == food_pos.y);
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Increment move counter
  move_count_++;
  
  // Check if maximum moves reached
  if (move_count_ >= kMaxMoves) {
    return false;  // Game over
  }
  
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    return false;  // Game over
  }
  
  // Check if food is consumed
  if (CheckFoodConsumption(*snake, *food)) {
    // Grow the snake
    snake->Grow();
    
    // Consume the food
    food->Consume();
  }
  
  return true;  // Continue game
}