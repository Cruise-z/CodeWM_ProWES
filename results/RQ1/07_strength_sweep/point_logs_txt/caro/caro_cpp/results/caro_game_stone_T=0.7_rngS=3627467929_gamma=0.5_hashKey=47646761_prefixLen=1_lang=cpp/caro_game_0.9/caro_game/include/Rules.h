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
    
    // Check if there is a winner on the board
    // Returns:
    //   true if there is a winner, false otherwise
    bool check_win() const;
    
    // Check if the game is a draw
    // Returns:
    //   true if the game is a draw, false otherwise
    bool check_draw() const;
    
    // Reset the game state
    void reset_game();
};

#endif // RULES_H