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

#include <vector>
#include <cstdint>

/**
 * @brief Represents the rules of the Tic Tac Toe game.
 * 
 * This class handles the game logic, including checking for wins,
 * draws, and other rule-related validations.
 */
class Rules {
 public:
  /**
   * @brief Constructs a new Rules object.
   * 
   * Initializes the rules with an empty board state.
   */
  Rules();

  /**
   * @brief Destroys the Rules object.
   */
  ~Rules();

  /**
   * @brief Checks if there is a winner on the board.
   * 
   * @return true if there is a winning condition, false otherwise.
   */
  bool check_win() const;

  /**
   * @brief Checks if the game is a draw.
   * 
   * @return true if the game is a draw, false otherwise.
   */
  bool check_draw() const;

  /**
   * @brief Updates the board state with a player's move.
   * 
   * @param position The position (0-8) where the mark should be placed.
   * @param player_id The ID of the player making the move (1 or 2).
   */
  void update_board(std::int32_t position, std::int32_t player_id);

  /**
   * @brief Gets the current state of the board.
   * 
   * @return A vector representing the board state, where:
   *         0 = empty cell,
   *         1 = player 1's mark,
   *         2 = player 2's mark.
   */
  const std::vector<std::int32_t>& get_board_state() const;

 private:
  /**
   * @brief Vector representing the current state of the board.
   * 
   * Each element represents a cell on the board:
   * 0 = empty, 1 = player 1, 2 = player 2
   */
  std::vector<std::int32_t> board_state_;
  
  /**
   * @brief Helper method to check for a winning condition.
   * 
   * @return true if there is a winning line, false otherwise.
   */
  bool check_winner() const;
  
  /**
   * @brief Helper method to check for a draw condition.
   * 
   * @return true if the board is full and no winner, false otherwise.
   */
  bool check_for_draw() const;
};

#endif  // INCLUDE_RULES_H_