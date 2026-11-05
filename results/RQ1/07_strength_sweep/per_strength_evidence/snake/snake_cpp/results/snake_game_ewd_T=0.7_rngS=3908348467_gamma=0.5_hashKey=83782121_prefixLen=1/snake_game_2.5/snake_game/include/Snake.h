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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include <utility>

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class manages the snake's position, growth, and movement
 * within the game map. It provides methods for moving the snake and
 * growing its body when it consumes food.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position based on its current direction.
     * The tail segment is removed, and a new head segment is added
     * in the direction of movement.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment to its body.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     * This method is typically called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x and y coordinates of the snake's head.
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current positions of all segments of the snake.
     * 
     * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment.
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return true if the snake's head has collided with any part of its body, false otherwise.
     */
    bool check_self_collision() const;

private:
    static constexpr int kDefaultInitialLength = 3;  ///< Default initial length of the snake.
    static constexpr int kDefaultInitialX = 10;      ///< Default initial x coordinate of the snake's head.
    static constexpr int kDefaultInitialY = 10;      ///< Default initial y coordinate of the snake's head.
    
    std::vector<std::pair<int, int>> body_;          ///< Vector storing positions of all snake segments.
    std::pair<int, int> direction_;                  ///< Current movement direction of the snake.
    static constexpr int kMoveUp[2] = {0, -1};       ///< Direction vector for moving up.
    static constexpr int kMoveDown[2] = {0, 1};      ///< Direction vector for moving down.
    static constexpr int kMoveLeft[2] = {-1, 0};     ///< Direction vector for moving left.
    static constexpr int kMoveRight[2] = {1, 0};     ///< Direction vector for moving right.
};

#endif  // INCLUDE_SNAKE_H_