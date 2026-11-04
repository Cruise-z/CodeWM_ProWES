"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final game status."""
    # Create a new game with default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves are: (7,3), (7,4), (7,5), (7,6), (7,7), (7,8), (7,9), (7,10), (7,11)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()