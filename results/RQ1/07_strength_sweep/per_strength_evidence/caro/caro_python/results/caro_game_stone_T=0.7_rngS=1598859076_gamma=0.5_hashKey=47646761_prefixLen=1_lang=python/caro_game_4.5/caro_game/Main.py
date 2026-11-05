"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for X on the ninth move.
    This function is deterministic and side-effect free except for printing.
    
    Returns:
        The final CaroGame instance after executing the nine moves.
    """
    # Create a new game with default settings
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Position coordinates are chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - completes a horizontal line of 5 X's
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")