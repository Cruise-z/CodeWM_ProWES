#ifndef RULES_H
#define RULES_H

// Forward declarations to avoid circular dependencies
class Player;

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner
    bool check_win();
    
    // Check if the game is a draw
    bool check_draw();
    
    // Reset the game state
    void reset_game();
    
    // Set the board state (for testing purposes)
    void set_board_state(const bool board[9]);
    
    // Get the current board state
    void get_board_state(bool board[9]) const;

private:
    // Board state representation
    static const int BOARD_SIZE = 9;
    bool board_[BOARD_SIZE];
    
    // Helper function to check rows
    bool check_rows() const;
    
    // Helper function to check columns
    bool check_columns() const;
    
    // Helper function to check diagonals
    bool check_diagonals() const;
};

#endif // RULES_H