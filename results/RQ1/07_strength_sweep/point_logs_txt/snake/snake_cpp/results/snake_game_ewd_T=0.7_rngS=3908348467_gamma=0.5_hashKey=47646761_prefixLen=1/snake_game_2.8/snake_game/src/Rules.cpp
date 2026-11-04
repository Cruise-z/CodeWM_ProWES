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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Check boundary collision
  if (head_position.first < 0 || 
      head_position.first >= map.kWidth ||
      head_position.second < 0 || 
      head_position.second >= map.kHeight) {
    return true;
  }
  
  // Check self collision (skip the head when checking)
  auto positions = snake.GetPosition();
  for (size_t i = 1; i < positions.size(); ++i) {
    if (positions[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head_position = snake.GetPosition().front();
  
  // Get the food position
  auto food_position = food.GetPosition();
  
  // Check if snake head position matches food position
  return head_position == food_position;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // In a more complex implementation, this might handle scoring,
  // level progression, or other state changes
  
  // For now, we just update the game_over_ flag if needed
  if (CheckCollision(*snake, map)) {
    game_over_ = true;
  }
}