"""Entry point for the Caro game demo execution."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence for a horizontal win by X
    # These coordinates represent a horizontal line of 5 stones starting at (7, 0) 
    # for the first player X (row 7, columns 0 through 4).
    moves = [
        (7, 0),  # First move by X
        (7, 1),  # Second move by O (counterplay)
        (7, 2),  # Third move by X
        (7, 3),  # Fourth move by O (counterplay)
        (7, 4),  # Fifth move by X
        (7, 5),  # Sixth move by O (counterplay)
        (7, 6),  # Seventh move by X
        (7, 7),  # Eighth move by O (counterplay)
        (7, 8),  # Ninth move by X (wins horizontally)
    ]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status after the canonical nine moves
    print(f"Status: {game.status().value}")
    
    # Return game instance in case tests want to inspect further
    return game

if __name__ == "__main__":
    run_demo()