"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal win for Player.X
    on the ninth move. This function performs exactly the moves described
    in the specification and returns the game object in its final state.
    
    Returns:
        CaroGame: The game object in its final state after nine moves.
    """
    # Construct game with default size 15 and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win
    # These moves are chosen to create a line of 5 X's horizontally
    # on the first row (row 0) after the ninth move
    moves: List[tuple[int, int]] = [
        (0, 0),  # X plays first
        (1, 0),  # O plays second
        (0, 1),  # X plays third
        (1, 1),  # O plays fourth
        (0, 2),  # X plays fifth
        (1, 2),  # O plays sixth
        (0, 3),  # X plays seventh
        (1, 3),  # O plays eighth
        (0, 4),  # X plays ninth - should win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return final state
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")