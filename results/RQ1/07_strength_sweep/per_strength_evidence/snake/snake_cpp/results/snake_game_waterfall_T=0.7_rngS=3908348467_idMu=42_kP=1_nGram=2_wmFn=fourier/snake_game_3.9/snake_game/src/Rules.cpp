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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  auto head_position = snake.GetHeadPosition();
  if (!map.IsWithinBounds(head_position)) {
    return true;
  }
  
  // Check if snake has collided with itself
  if (snake.HasCollisionWithSelf()) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  auto snake_head = snake.GetHeadPosition();
  auto food_position = food.GetPosition();
  
  return PositionsEqual(snake_head, food_position);
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // This method currently does nothing as the game loop handles the logic,
  // but it's included for potential future expansion.
  // For now, it serves as a placeholder for any game state updates that might be needed.
  
  // Example of possible future implementation:
  // - Score tracking
  // - Level progression
  // - Game over conditions
  
  // Currently, all logic is handled in Game::Run()
  // This method exists to provide a clear separation of concerns
  // and allow for easy extension of game state management
}

bool Rules::PositionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
  return (pos1.first == pos2.first && pos1.second == pos2.second);
}