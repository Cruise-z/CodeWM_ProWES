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

private:
    // Board state representation
    static const int BOARD_SIZE = 9;
    bool board_state[BOARD_SIZE];
    
    // Current player (X or O)
    char current_player;
    
    // Helper method to check win condition for a specific player
    bool check_winner_for_player(char player);
    
    // Helper method to check if a line (row, column, diagonal) is won
    bool check_line(int a, int b, int c, char player);
};

#endif // RULES_H