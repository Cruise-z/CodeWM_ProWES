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
  Position head = snake.GetHead();
  
  // Check if head is outside map boundaries
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  std::vector<Position> positions = snake.GetPositions();
  // Remove the head from the positions to check (we don't want head to collide with itself)
  positions.erase(positions.begin());
  
  // Check if head position matches any body segment
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  Position head = snake.GetHead();
  
  // Get the food's position
  Position food_pos = food.GetPosition();
  
  // Check if head and food occupy the same position
  return head == food_pos;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, 
                           const Position& direction) {
  // Move the snake
  snake.Move(direction);
  
  // Check for collisions
  if (CheckCollision(snake, map)) {
    return false; // Game over due to collision
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Increment score
    score_++;
    
    // Generate new food
    food.Generate(map, snake.GetPositions());
  }
  
  return true; // Game continues
}