"""Entry point for the Caro game demo execution."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demonstration sequence."""
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine canonical moves to achieve a horizontal win by X
    # These coordinates represent a horizontal line of 5 stones starting at (7,3)
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11)  # Player X (wins horizontally)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status after the canonical sequence completes
    print(f"Status: {game.status().value}")
    

if __name__ == "__main__":
    run_demo()