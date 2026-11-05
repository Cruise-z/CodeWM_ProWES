"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic, headless demonstration
    that exercises the core game mechanics.
    
    Returns:
        A CaroGame instance in the final state (X_WON status).
    """
    # Initialize the game with default 15x15 board and Player X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")