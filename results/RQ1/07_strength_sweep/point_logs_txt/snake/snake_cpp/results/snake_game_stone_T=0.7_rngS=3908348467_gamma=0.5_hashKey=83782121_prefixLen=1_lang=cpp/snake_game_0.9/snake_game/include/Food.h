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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

class Map;

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food items and consuming them. It ensures that food
 * appears at valid positions on the game map.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position. The actual position
   * should be set by calling Generate() with a valid map.
   */
  Food();

  /**
   * @brief Generates a new food item at a random valid position.
   * 
   * Places the food at a position that is not occupied by the snake.
   * This method should be called when the snake eats the current food
   * or when initializing the game.
   * 
   * @param map The game map to generate food on
   */
  void Generate(const Map& map);

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the food as consumed. After calling this method, Generate()
   * should be called to place new food.
   */
  void Consume();

  /**
   * @brief Gets the current x position of the food.
   * 
   * @return int The x-coordinate of the food's position
   */
  int GetX() const;

  /**
   * @brief Gets the current y position of the food.
   * 
   * @return int The y-coordinate of the food's position
   */
  int GetY() const;

  /**
   * @brief Checks if the food is currently active (not consumed).
   * 
   * @return bool True if the food is active, false otherwise
   */
  bool IsActive() const;

 private:
  /// Current x position of the food
  int x_position_;
  
  /// Current y position of the food
  int y_position_;
  
  /// Flag indicating whether the food is currently active
  bool is_active_;
};

#endif  // INCLUDE_FOOD_H_