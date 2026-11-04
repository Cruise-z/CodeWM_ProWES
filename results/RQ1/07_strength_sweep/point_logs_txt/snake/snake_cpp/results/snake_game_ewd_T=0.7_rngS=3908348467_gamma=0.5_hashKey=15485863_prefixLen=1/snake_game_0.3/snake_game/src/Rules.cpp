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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
  // Get the head position
  Position head = snake.getHeadPosition();
  
  // Check if head collides with boundaries
  if (!map_.isValidPosition(head)) {
    return true;
  }
  
  // Check if head collides with body (skip the head itself)
  const auto& body = snake.getBody();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  Position head = snake.getHeadPosition();
  return food.isAtPosition(head);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
  // This method is currently a placeholder for potential future game state updates
  // In the current implementation, game state updates happen in the Game::run() method
  // This method could be extended to handle more complex game logic if needed
}