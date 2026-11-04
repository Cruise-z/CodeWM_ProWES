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
    //   position: integer representing the position on the board (0-8)
    // Returns:
    //   true if the mark was placed successfully, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H