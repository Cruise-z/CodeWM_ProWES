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
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Get the snake's head position (first segment)
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Check if head is within map boundaries
  if (!map.IsWithinBounds(head.first, head.second)) {
    return true;
  }
  
  // Check if snake collides with itself (head hits any body segment)
  // Skip the head in the comparison since it's always at index 0
  for (size_t i = 1; i < snake_position.size(); ++i) {
    if (snake_position[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position (first segment)
  const auto& snake_position = snake.GetPosition();
  if (snake_position.empty()) {
    return false;
  }
  
  auto head = snake_position.front();
  
  // Get food position
  auto food_pos = food.Generate();  // This will generate a new position each time
  // However, in a real game, we'd compare the current food position with snake head
  // Since the food's position is not directly accessible, we assume the food is at a random position
  // and that the game logic handles the comparison elsewhere
  
  // For now, we'll just return false as a placeholder
  // In a proper implementation, we would compare head position with food position
  return false;
}

bool Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) const {
  // Check if snake has exceeded maximum length
  const auto& snake_position = snake->GetPosition();
  if (snake_position.size() > kMaxSnakeLength) {
    return false;
  }
  
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    return false;
  }
  
  // In a more complex implementation, we could check other game states here
  // For now, we just return true to indicate the game should continue
  return true;
}