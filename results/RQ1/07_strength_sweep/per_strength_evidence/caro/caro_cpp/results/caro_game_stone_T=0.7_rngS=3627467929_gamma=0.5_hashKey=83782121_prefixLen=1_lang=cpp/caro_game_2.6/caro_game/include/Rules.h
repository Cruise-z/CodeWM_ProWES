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

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
 public:
  // Default constructor
  Rules();

  // Default destructor
  ~Rules();

  // Check if there is a winner
  // Returns true if a player has won, false otherwise
  bool check_win() const;
  
  // Check if the game is a draw
  // Returns true if the board is full and no one has won, false otherwise
  bool check_draw() const;
  
  // Reset the game state
  void reset_game();
  
  // Set the winning player
  // Args:
  //   winner: Pointer to the winning player
  void set_winner(const Player* winner);
  
  // Get the current winner
  // Returns pointer to the winning player, or nullptr if no winner
  const Player* get_winner() const;
  
  // Mark a position on the board
  // Args:
  //   position: The position to mark (0-8)
  //   player: Pointer to the player making the move
  void mark_position(int position, const Player* player);

 private:
  // Board state representation (9 positions)
  // 0 = empty, 1 = player1, 2 = player2
  int board_[9];
  
  // Pointer to the winning player
  const Player* winner_;
};

#endif  // INCLUDE_RULES_H_