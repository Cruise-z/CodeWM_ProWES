"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X
    on the ninth move. This function performs exactly nine moves as
    defined by the specification, then returns the game object.

    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    # Construct the game with default size 15 and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X places at (7, 0)
        (6, 0),  # O places at (6, 0)
        (7, 1),  # X places at (7, 1)
        (6, 1),  # O places at (6, 1)
        (7, 2),  # X places at (7, 2)
        (6, 2),  # O places at (6, 2)
        (7, 3),  # X places at (7, 3)
        (6, 3),  # O places at (6, 3)
        (7, 4),  # X places at (7, 4) - wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo sequence 
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")