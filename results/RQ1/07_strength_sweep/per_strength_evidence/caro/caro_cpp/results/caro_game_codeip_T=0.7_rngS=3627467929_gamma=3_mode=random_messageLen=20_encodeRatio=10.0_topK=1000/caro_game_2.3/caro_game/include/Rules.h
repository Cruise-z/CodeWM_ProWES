#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

/**
 * Rules class handles the game rules for Tic Tac Toe
 * This includes checking for wins, draws, and other game state conditions
 */
class Rules {
public:
    Rules() = default;
    virtual ~Rules() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    /**
     * Check if there is a winner in the current game state
     * @return true if there is a winner, false otherwise
     */
    virtual bool check_win() const = 0;
    
    /**
     * Check if the game is a draw
     * @return true if the game is a draw, false otherwise
     */
    virtual bool check_draw() const = 0;
    
    /**
     * Check if a move is valid
     * @param position The position to check
     * @return true if the move is valid, false otherwise
     */
    virtual bool is_valid_move(int position) const = 0;
};

#endif // TICTACTOE_RULES_H