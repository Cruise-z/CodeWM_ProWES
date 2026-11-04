#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Check if there is a winner on the board
    // Returns true if there is a winner, false otherwise
    bool check_win() const;
    
    // Check if the game is a draw (board full, no winner)
    // Returns true if the game is a draw, false otherwise
    bool is_draw() const;
    
    // Check if a position is valid (between 0 and 8 inclusive)
    // Returns true if position is valid, false otherwise
    bool is_valid_position(int position) const;
    
    // Place a mark for a player at the specified position
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position, const Player& player);
    
    // Get the current state of the board
    // Returns an array representing the board state
    // Each element represents a cell: 0 = empty, 1 = player1, 2 = player2
    int get_board_state() const;
};

#endif // RULES_H