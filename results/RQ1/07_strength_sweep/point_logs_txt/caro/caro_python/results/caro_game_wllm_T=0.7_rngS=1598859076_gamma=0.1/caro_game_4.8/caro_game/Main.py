"""Entry point for the Caro game demonstration."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demonstration and print result."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Execute exactly the canonical nine-move sequence
    # Moves are: (7,3), (7,4), (7,5), (7,6), (7,7), (7,8), (7,9), (7,10), (7,11)
    # These create a horizontal line for X, winning on the 9th move
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()