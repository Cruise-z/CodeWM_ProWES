"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> None:
    """Execute the canonical nine-move demo and print the final game status."""
    # Create a new game with default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # Moves are: (0,0), (0,1), (0,2), (0,3), (0,4), (0,5), (0,6), (0,7), (0,8)
    # These form a horizontal line for X which will result in a win on the 9th move
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status once
    print(f"Status: {game.status().value}")

if __name__ == "__main__":
    run_demo()