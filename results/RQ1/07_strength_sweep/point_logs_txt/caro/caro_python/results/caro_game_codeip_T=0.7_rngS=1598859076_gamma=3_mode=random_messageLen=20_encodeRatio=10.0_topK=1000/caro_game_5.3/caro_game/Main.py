"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final game status."""
    # Create a new game with default settings
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves are chosen to create a horizontal line of X stones
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X (wins on the 9th move)
    ]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status once
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()