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

#include "Food.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position. The actual position
 * will be set by the Generate method.
 */
Food::Food() : consumed_(true), rng_(std::random_device{}()) {
  // Initialize position to a default value
  position_ = {0, 0};
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a random location on the game map that is not
 * currently occupied by the snake.
 * 
 * @param max_x Maximum x-coordinate for food placement.
 * @param max_y Maximum y-coordinate for food placement.
 * @param snake_positions Positions occupied by the snake.
 */
void Food::Generate(int max_x, int max_y, const std::vector<Position>& snake_positions) {
  if (max_x < 0 || max_y < 0) {
    throw std::invalid_argument("Map dimensions must be non-negative");
  }
  
  // If there are no snake positions, we can place food anywhere
  if (snake_positions.empty()) {
    std::uniform_int_distribution<int> x_dist(0, max_x);
    std::uniform_int_distribution<int> y_dist(0, max_y);
    position_ = {x_dist(rng_), y_dist(rng_)};
    consumed_ = false;
    return;
  }
  
  // Try to find a valid position for the food
  int attempts = 0;
  const int max_attempts = 1000;  // Prevent infinite loops
  
  do {
    std::uniform_int_distribution<int> x_dist(0, max_x);
    std::uniform_int_distribution<int> y_dist(0, max_y);
    position_ = {x_dist(rng_), y_dist(rng_)};
    
    // Check if this position is occupied by the snake
    bool occupied = std::find(snake_positions.begin(), snake_positions.end(), position_) 
                    != snake_positions.end();
    
    if (!occupied) {
      consumed_ = false;
      return;
    }
    
    attempts++;
  } while (attempts < max_attempts);
  
  // If we couldn't find a valid position, just place it at a known safe spot
  position_ = {0, 0};
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed. After consumption, the food should be regenerated
 * before the next use.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Checks if food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food item.
 */
Food::Position Food::GetPosition() const {
  return position_;
}