#ifndef TICTACTOE_RULES_H
#define TICTACTOE_RULES_H

class Rules {
public:
    // Constructor
    Rules();
    
    // Destructor
    ~Rules();
    
    // Check if there is a winner
    // Returns true if there is a winning condition, false otherwise
    bool check_win() const;

private:
    // Board state - could be represented as array or grid
    // For simplicity, we'll use a fixed-size array for a 3x3 board
    // 0 = empty, 1 = player1 mark, 2 = player2 mark
    static const int BOARD_SIZE = 9;
    int board_[BOARD_SIZE];
    
    // Initialize the board to all empty spaces
    void initialize_board();
    
    // Check rows for a win
    bool check_rows() const;
    
    // Check columns for a win
    bool check_columns() const;
    
    // Check diagonals for a win
    bool check_diagonals() const;
};

#endif // TICTACTOE_RULES_H