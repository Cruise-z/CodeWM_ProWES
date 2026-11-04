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
#include "Map.h"
#include <algorithm>

Rules::Rules() : bounds_(10, 10) {}

Rules::Rules(int width, int height) : bounds_(width, height) {}

bool Rules::CheckCollision(const Snake& snake, const std::pair<int, int>& head_position) const {
  // Check if snake head hits the boundaries
  if (!Map(bounds_.first, bounds_.second).IsValidPosition(head_position)) {
    return true;
  }

  // Check if snake head collides with any body segment
  const auto& snake_position = snake.GetPosition();
  // Start from index 1 to skip the head
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head_position) {
      return true;
    }
  }

  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  const auto& snake_position = snake.GetPosition();
  const auto& food_position = food.Consume();
  
  // Check if snake head is at the same position as food
  if (!snake_position.empty() && snake_position[0] == food_position) {
    return true;
  }
  
  return false;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const std::pair<int, int>& head_position) const {
  // This method is intended to update the game state based on current conditions
  // For now, it's a placeholder as the actual logic is handled in the Game class
  // In a more complex implementation, this could handle scoring, level progression, etc.
}