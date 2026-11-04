"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function is deterministic and side-effect free except for printing.
    
    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)  # This move should cause X to win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().name}")