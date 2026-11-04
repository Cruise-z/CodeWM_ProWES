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

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Position head = snake.GetHead();
  if (!map.IsValidPosition(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We only need to check against the body segments (excluding head)
  for (size_t i = 1; i < snake.GetLength(); ++i) {
    if (snake.GetBodySegment(i) == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsAvailable()) {
    return false;
  }
  
  Position head = snake.GetHead();
  Position food_pos = food.GetPosition();
  
  return head == food_pos;
}

void Rules::UpdateGameState(Snake* snake, Food* food, const Map& map) {
  // Check for collisions
  if (CheckCollision(*snake, map)) {
    // In a more complex game, we might want to handle game over here
    // For now, we just return as the game loop will handle it
    return;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(*snake, *food)) {
    snake->Grow();
    food->Consume();
    // Generate new food at a random valid position
    food->Generate(map.GetDimensions());
  }
}