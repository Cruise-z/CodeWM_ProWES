#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Parameters:
    //   position: integer representing the board position (0-8)
    // Returns:
    //   true if mark was placed successfully, false otherwise
    bool place_mark(int position);
    
    // Get the player's mark (could be 'X' or 'O')
    // Returns:
    //   character representing the player's mark
    char get_mark() const;
    
private:
    // Player's mark (typically 'X' or 'O')
    char mark_;
};

#endif // PLAYER_H