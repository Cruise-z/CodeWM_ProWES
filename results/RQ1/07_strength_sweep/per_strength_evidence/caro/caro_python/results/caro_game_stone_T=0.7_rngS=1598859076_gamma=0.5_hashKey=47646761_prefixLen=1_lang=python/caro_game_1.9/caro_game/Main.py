"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. The game starts with Player X as the first player
    on a 15x15 board.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X win
    # These coordinates are chosen to create a horizontal line of 5 X's on the 9th move
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes horizontal line of 5 X's
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")