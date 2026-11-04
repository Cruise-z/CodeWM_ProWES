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
  // Check if snake head is out of bounds
  auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake has collided with itself
  return snake.HasSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // If food is not active, it cannot be consumed
  if (!food.IsActive()) {
    return false;
  }
  
  // Get positions of snake head and food
  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  // Check if they are at the same position
  return PositionsEqual(snake_head, food_position);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method is responsible for updating game state based on current conditions
  // In a real implementation, this might handle things like score updates,
  // level progression, etc.
  
  // For now, we focus on the core mechanics: collision checking and food consumption
  
  // Note: The actual snake movement and food generation happens outside this 
  // method in the Game loop. This method just handles the state updates.
}

bool Rules::PositionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
  return (pos1.first == pos2.first && pos1.second == pos2.second);
}