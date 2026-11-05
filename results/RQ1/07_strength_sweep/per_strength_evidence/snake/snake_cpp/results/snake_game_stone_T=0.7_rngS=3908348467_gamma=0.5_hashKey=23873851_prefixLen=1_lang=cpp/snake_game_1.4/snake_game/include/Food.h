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

/**
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods
 * to generate new food and handle food consumption by the snake.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food object.
   * 
   * Initializes the food at a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * Places the food at a new random location on the game map.
   */
  void generate();

  /**
   * @brief Handles food consumption by the snake.
   * 
   * This method is called when the snake eats the food.
   * It typically triggers the generation of new food.
   */
  void consume();

  /**
   * @brief Gets the x-coordinate of the food position.
   * 
   * @return int The x-coordinate of the food position
   */
  int get_x() const;

  /**
   * @brief Gets the y-coordinate of the food position.
   * 
   * @return int The y-coordinate of the food position
   */
  int get_y() const;

 private:
  int x_;  ///< The x-coordinate of the food position
  int y_;  ///< The y-coordinate of the food position
};

#endif  // INCLUDE_FOOD_H_