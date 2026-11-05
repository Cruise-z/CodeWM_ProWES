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
#include <cstdint>

/**
 * @brief Direction enum for snake movement.
 */
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Position struct to represent coordinates.
 */
struct Position {
    int32_t x;
    int32_t y;
    
    /**
     * @brief Default constructor.
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int32_t x, int32_t y) : x(x), y(y) {}
};

/**
 * @brief Snake entity class.
 * 
 * This class represents the snake in the game, handling its movement,
 * growth, and position tracking.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object.
     * 
     * Initializes the snake with a default position at the center of the map.
     */
    Snake();

    /**
     * @brief Destroy the Snake object.
     */
    ~Snake() = default;

    /**
     * @brief Move the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * 
     * @param direction The direction to move the snake.
     */
    void Move(Direction direction);

    /**
     * @brief Grow the snake by adding a new segment.
     * 
     * Increases the snake's length by one segment at its current head position.
     */
    void Grow();

    /**
     * @brief Get the current position of the snake's head.
     * 
     * @return Position The current head position of the snake.
     */
    Position GetPosition() const;

    /**
     * @brief Get the entire body of the snake.
     * 
     * @return std::vector<Position> Vector containing all positions of the snake's body.
     */
    std::vector<Position> GetBody() const;

    /**
     * @brief Check if the snake has collided with itself.
     * 
     * @return true if the snake has collided with itself, false otherwise.
     */
    bool HasCollision() const;

private:
    /// @brief The body segments of the snake
    std::vector<Position> body_;
    
    /// @brief Current direction of movement
    Direction current_direction_;
    
    /// @brief Previous direction of movement (to prevent 180-degree turns)
    Direction previous_direction_;
};

#endif  // INCLUDE_SNAKE_H_