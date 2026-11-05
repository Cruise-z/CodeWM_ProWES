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
    
    // Check if there's a winner
    // Returns true if there's a winner, false otherwise
    bool check_win(const Player& player1, const Player& player2);
    
    // Check if the game is a draw
    // Returns true if the game is a draw, false otherwise
    bool check_draw();
    
    // Reset the game state
    void reset_game();
};

#endif // RULES_H