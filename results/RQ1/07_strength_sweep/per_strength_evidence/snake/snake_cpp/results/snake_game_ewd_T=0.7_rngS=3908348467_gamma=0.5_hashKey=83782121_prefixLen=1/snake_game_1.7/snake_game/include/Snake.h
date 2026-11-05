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
 * The Snake class manages the snake's position, growth, and movement logic.
 * It provides methods to move the snake and grow its body when consuming food.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default starting position.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     * 
     * Updates the snake's position by moving its head one cell forward
     * in the current direction while maintaining the body segments.
     */
    void move();

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     * 
     * Increases the snake's length by one segment. This method is typically
     * called when the snake consumes food.
     */
    void grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return std::pair<int, int> The x,y coordinates of the snake's head
     */
    std::pair<int, int> get_head_position() const;

    /**
     * @brief Gets the current positions of all snake segments.
     * 
     * @return std::vector<std::pair<int, int>> Vector of x,y coordinates for each segment
     */
    std::vector<std::pair<int, int>> get_body_positions() const;

    /**
     * @brief Sets the direction for the snake's next move.
     * 
     * @param dx Change in x coordinate for the next move
     * @param dy Change in y coordinate for the next move
     */
    void set_direction(int dx, int dy);

    /**
     * @brief Checks if the snake has collided with itself.
     * 
     * @return true if the snake's head has collided with any body segment
     * @return false otherwise
     */
    bool check_self_collision() const;

private:
    std::vector<std::pair<int, int>> body_;  ///< The snake's body segments
    int dx_;                                 ///< Direction change in x coordinate
    int dy_;                                 ///< Direction change in y coordinate
    static constexpr int kDefaultHeadX_ = 10;///< Default x coordinate for snake head
    static constexpr int kDefaultHeadY_ = 10;///< Default y coordinate for snake head
    static constexpr int kDefaultLength_ = 3;///< Default initial length of the snake
};

#endif  // INCLUDE_SNAKE_H_