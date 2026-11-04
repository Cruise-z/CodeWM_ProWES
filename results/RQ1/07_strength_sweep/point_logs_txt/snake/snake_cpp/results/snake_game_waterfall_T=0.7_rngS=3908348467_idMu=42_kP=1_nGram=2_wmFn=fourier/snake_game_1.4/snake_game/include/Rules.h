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

#ifndef INCLUDE_RULES_H_
#define INCLUDE_RULES_H_

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
 public:
  // Default constructor
  Rules();

  // Deleted copy constructor
  Rules(const Rules&) = delete;

  // Deleted assignment operator
  Rules& operator=(const Rules&) = delete;

  // Check if the snake has collided with itself or the map boundaries
  bool CheckCollision(const Snake& snake, const Map& map) const;

  // Check if the snake has consumed the food
  bool CheckFoodConsumption(const Snake& snake, const Food& food) const;

  // Update the game state based on current conditions
  void UpdateGameState(Snake& snake, Food& food, const Map& map);

 private:
  // Helper method to check if snake head collides with any body segment
  bool HasSelfCollision(const Snake& snake) const;

  // Helper method to check if snake head is out of map bounds
  bool IsOutOfBounds(const Snake& snake, const Map& map) const;
};

#endif  // INCLUDE_RULES_H_