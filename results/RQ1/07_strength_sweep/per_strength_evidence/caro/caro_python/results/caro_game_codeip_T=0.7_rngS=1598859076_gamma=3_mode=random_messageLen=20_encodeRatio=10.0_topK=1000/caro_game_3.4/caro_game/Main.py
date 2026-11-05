"""Entry point for the Caro game demo execution."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence and return the final game state.
    
    The sequence results in a horizontal win for Player X on the ninth move.
    Prints a single status line and exits.
    
    Returns:
        The CaroGame instance in its final state after the demo.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win by X
    # These coordinates are chosen to create a horizontal line of 5 stones
    # after the ninth move in the top row (row 0)
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - This should result in a win for X
    ]
    
    # Execute the moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Print final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()