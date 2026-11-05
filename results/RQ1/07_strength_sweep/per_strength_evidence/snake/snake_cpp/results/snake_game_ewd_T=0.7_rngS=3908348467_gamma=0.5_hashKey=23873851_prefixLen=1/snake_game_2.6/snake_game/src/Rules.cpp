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

namespace snake_game {

bool Rules::CheckCollision(const Snake& snake, const Map& map) {
  // Get the snake's head position
  auto head = snake.GetBody().front();
  
  // Check if head collides with any body segment (except the head itself)
  auto body = snake.GetBody();
  // Skip the first element (head) when checking for collisions
  for (size_t i = 1; i < body.size(); ++i) {
    if (head == body[i]) {
      return true;
    }
  }
  
  // Check if head is out of bounds
  if (!map.IsInBounds(head)) {
    return true;
  }
  
  return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) {
  // Check if snake head position matches food position
  auto head = snake.GetBody().front();
  auto food_pos = food.GetPosition();
  
  return head == food_pos;
}

GameState Rules::UpdateGameState(const Snake& snake,
                                 const Food& food,
                                 const Map& map) {
  // Check for collision first
  if (CheckCollision(snake, map)) {
    return GameState::GAME_OVER;
  }
  
  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    return GameState::FOOD_CONSUMED;
  }
  
  // Game is still running
  return GameState::RUNNING;
}

}  // namespace snake_game