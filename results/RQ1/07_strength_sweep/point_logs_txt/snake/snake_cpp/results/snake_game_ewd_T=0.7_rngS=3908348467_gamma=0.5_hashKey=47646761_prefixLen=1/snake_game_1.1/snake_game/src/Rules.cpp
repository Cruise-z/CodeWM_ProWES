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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings. This class
 * does not require any parameters as all game state is provided
 * through method calls.
 */
Rules::Rules() : game_over_(false) {}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * Determines whether the snake's head has moved outside the valid
 * playing area defined by the game map.
 * 
 * @param snake Reference to the snake object.
 * @param map Reference to the game map.
 * @return true if collision with boundaries occurred, false otherwise.
 */
bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
  auto head_position = snake.GetPosition().front();
  return !map.IsWithinBounds(head_position);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has intersected with any of its
 * body segments, indicating a self-collision.
 * 
 * @param snake Reference to the snake object.
 * @return true if self-collision detected, false otherwise.
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
  return snake.HasCollisionWithSelf();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently positioned at the
 * same location as the food item.
 * 
 * @param snake Reference to the snake object.
 * @param food Reference to the food object.
 * @return true if food consumption occurred, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
  if (!food.IsActive()) {
    return false;
  }
  
  auto snake_head = snake.GetPosition().front();
  auto food_position = food.GetPosition();
  
  return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies all relevant game rules to update the state of the game.
 * This includes handling food consumption, snake growth, and game over
 * conditions.
 * 
 * @param snake Reference to the snake object to update.
 * @param food Reference to the food object to update.
 * @param map Reference to the game map (used for boundary checks).
 * @return true if game should continue, false if game over condition met.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (CheckBoundaryCollision(snake, map) || CheckSelfCollision(snake)) {
    game_over_ = true;
    return false;
  }
  
  // Check for food consumption
  if (CheckFoodConsumption(snake, food)) {
    // Grow the snake
    snake.Grow();
    
    // Consume the food
    food.Consume();
    
    // Generate new food
    food.Generate(map, snake);
  }
  
  // Return true to continue game if not over
  return !game_over_;
}