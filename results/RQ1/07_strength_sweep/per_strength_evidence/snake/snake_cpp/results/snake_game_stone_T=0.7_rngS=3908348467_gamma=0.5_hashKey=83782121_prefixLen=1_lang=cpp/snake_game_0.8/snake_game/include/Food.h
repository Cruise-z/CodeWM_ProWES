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
 * @brief Represents the food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate new food at random positions and
 * to consume existing food when the snake eats it.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * Initializes the food with a default position.
   */
  Food();

  /**
   * @brief Generates new food at a random position.
   * 
   * This method places food at a random location on the game map,
   * ensuring it doesn't overlap with the snake's current position.
   */
  void Generate();

  /**
   * @brief Consumes the current food item.
   * 
   * Marks the current food as eaten and prepares for generating new food.
   * This method should be called when the snake successfully eats the food.
   */
  void Consume();

 private:
  // Food properties
  int x_position_;
  int y_position_;
  bool is_eaten_;
};

#endif  // INCLUDE_FOOD_H_