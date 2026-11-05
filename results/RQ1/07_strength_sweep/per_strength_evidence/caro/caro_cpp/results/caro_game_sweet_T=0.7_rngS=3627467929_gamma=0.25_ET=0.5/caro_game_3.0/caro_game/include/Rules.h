#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * Rules class handles the game rules for Tic Tac Toe
 * including win condition checking and game state validation
 */
class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    bool check_win() const;
    
    /**
     * Check if the game is a draw (board full with no winner)
     * @return true if the game is a draw, false otherwise
     */
    bool check_draw() const;
    
    /**
     * Validate if a move at the given position is legal
     * @param position The position to validate (0-8)
     * @return true if the move is valid, false otherwise
     */
    bool is_valid_move(int position) const;
};

#endif // TICTACTOE_RULES_H