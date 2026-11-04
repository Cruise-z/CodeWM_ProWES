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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

// Forward declaration to avoid including unnecessary headers
class Player;

#include <vector>
#include <cstdint>

/**
 * @brief Represents a player in the Tic Tac Toe game.
 * 
 * This class handles player actions such as placing marks on the board.
 */
class Player {
 public:
  /**
   * @brief Constructs a new Player object.
   * 
   * Initializes the player with an empty set of marks.
   */
  Player();

  /**
   * @brief Destroys the Player object.
   */
  ~Player();

  /**
   * @brief Places a mark at the specified position.
   * 
   * @param position The position (0-8) where the mark should be placed.
   *                 Positions correspond to a 3x3 grid numbered row by row:
   *                 0 1 2
   *                 3 4 5
   *                 6 7 8
   */
  void place_mark(std::int32_t position);

  /**
   * @brief Gets all positions where this player has placed marks.
   * 
   * @return A vector containing all the positions where this player has placed marks.
   */
  const std::vector<std::int32_t>& get_positions() const;

 private:
  /**
   * @brief Vector storing all positions where this player has placed marks.
   */
  std::vector<std::int32_t> positions_;
};

#endif  // INCLUDE_PLAYER_H_