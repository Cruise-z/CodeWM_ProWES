"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()

    # The canonical nine-move horizontal win sequence for X
    # These coordinates represent a horizontal line of 5 stones starting at (7,3)
    # Moves: (7,3), (7,4), (7,5), (7,6), (7,7) for X
    # Then: (6,3), (6,4), (6,5), (6,6) for O (trying to block)
    # Final: (7,8) for X (winning move - 5 stones total in horizontal line from 7,3)
    moves = [
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 8),  # X (winning move - 5 stones vertically in line from 7,3)
    ]
  
    # Apply each move in sequence  
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status - should show X_WON due to the canonical win 
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()