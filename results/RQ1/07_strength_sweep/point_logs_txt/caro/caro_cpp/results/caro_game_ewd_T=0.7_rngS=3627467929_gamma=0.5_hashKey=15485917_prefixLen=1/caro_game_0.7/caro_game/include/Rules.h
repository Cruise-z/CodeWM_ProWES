#ifndef RULES_H
#define RULES_H

class Rules {
public:
    Rules();
    ~Rules();
    
    // Check if there is a winner
    bool check_win() const;
    
    // Check if the game is a draw
    bool check_draw() const;
    
    // Reset the rules state for a new game
    void reset();
};

#endif // RULES_H