"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()

    # The canonical nine-move horizontal win sequence for X
    # These coordinates represent a horizontal line of 5 stones starting at (7,3)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X (wins on the 9th move)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status once
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
    run_demo()