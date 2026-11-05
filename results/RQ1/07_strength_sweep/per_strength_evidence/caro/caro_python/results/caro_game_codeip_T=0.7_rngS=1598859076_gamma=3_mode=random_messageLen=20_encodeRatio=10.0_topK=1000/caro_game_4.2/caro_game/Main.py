"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and Player.X going first
    game = CaroGame()

    # Execute exactly nine moves as per canonical sequence
    # These coordinates form a horizontal line for X
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - Should win here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status once
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
    run_demo()