"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()

    # The canonical nine-move horizontal win sequence for X
    # These coordinates represent a horizontal line of 5 stones starting at (7,3)
    moves = [
        (7, 3),  # X plays at (7,3)
        (7, 4),  # O plays at (7,4)
        (7, 2),  # X plays at (7,2)
        (7, 5),  # O plays at (7,5)
        (7, 1),  # X plays at (7,1)
        (7, 6),  # O plays at (7,6)
        (7, 0),  # X plays at (7,0)
        (7, 7),  # O plays at (7,7)
        (7, 8),  # X plays at (7,8) - wins!
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
    run_demo()