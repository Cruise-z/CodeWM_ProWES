"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute the exact nine-move canonical sequence for a horizontal win by X
    # These coordinates form a horizontal line of 5 stones starting at row 7, column 0
    moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 8),  # Player X (wins horizontally)
    ]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status once
    print(f"Status: {game.status().value}")
    
    return game

if __name__ == "__main__":
    run_demo()