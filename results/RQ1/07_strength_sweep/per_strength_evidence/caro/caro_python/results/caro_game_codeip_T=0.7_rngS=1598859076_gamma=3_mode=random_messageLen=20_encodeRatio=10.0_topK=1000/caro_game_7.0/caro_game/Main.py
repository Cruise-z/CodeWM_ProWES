"""Entry-point for the Caro game demo execution."""
from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo and return the final game state."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Exact canonical nine-move sequence for horizontal win by X
    # These coordinates form a horizontal line of 5 stones starting at (7,3)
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
        
    # Print final game status once
    print(f"Status: {game.status().value}")
    
    # Return game for potential testing
    return game


if __name__ == "__main__":
    run_demo()