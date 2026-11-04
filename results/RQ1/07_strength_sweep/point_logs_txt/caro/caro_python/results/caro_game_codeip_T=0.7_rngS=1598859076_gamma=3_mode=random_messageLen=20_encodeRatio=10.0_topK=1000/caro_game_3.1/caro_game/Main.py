"""Entry point for the Caro game demo."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state."""
    # Create a new game with default 15x15 board and Player.X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    # These moves form a horizontal line for Player X to win on the 9th move
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Print final status once and exit
    print(f"Status: {game.status().value}")
    return game

if __name__ == "__main__":
    run_demo()