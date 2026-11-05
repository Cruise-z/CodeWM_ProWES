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

/**
 * @brief Implements the rules of the Tic-Tac-Toe game
 * 
 * This class contains all the logic for determining game outcomes
 * such as win conditions and board status.
 */
class Rules {
 public:
  /**
   * @brief Construct a new Rules object
   */
  Rules();

  /**
   * @brief Destroy the Rules object
   */
  ~Rules();

  /**
   * @brief Check if the specified player has won the game
   * 
   * @param board An array representing the current state of the board (size 9)
   * @param player_id The player ID (1 or 2) to check for a win
   * @return true if the player has won, false otherwise
   */
  bool check_win(const int board[9], int player_id) const;

 private:
  /**
   * @brief Check if a specific line (row, column, diagonal) has the specified player's marks
   * 
   * @param board An array representing the current state of the board (size 9)
   * @param pos1 First position in the line
   * @param pos2 Second position in the line
   * @param pos3 Third position in the line
   * @param player_id The player ID (1 or 2) to check for
   * @return true if all three positions contain the player's mark, false otherwise
   */
  bool check_line(const int board[9], int pos1, int pos2, int pos3, int player_id) const;
};

#endif  // INCLUDE_RULES_H_