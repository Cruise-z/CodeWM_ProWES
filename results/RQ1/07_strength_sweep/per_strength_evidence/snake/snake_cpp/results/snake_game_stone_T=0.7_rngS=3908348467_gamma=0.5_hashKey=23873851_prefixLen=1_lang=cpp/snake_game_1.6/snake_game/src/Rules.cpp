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

Rules::Rules() : game_over_(false) {}

bool Rules::CheckSelfCollision(const Snake& snake) const {
  return snake.CheckSelfCollision();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  return (snake.GetHeadPosition() == food.GetPosition());
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  return !map.IsInside(snake.GetHeadPosition());
}

GameOutcome Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions with self or boundaries
  if (CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map)) {
    game_over_ = true;
    return GameOutcome::kGameOver;
  }

  // Check if food was consumed
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake when food is consumed
    snake.Grow();
    // Mark food as consumed
    food.Consume();
  }

  // Game continues
  return GameOutcome::kContinue;
}