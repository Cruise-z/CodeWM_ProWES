"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0) through (7, 4) - 5 in a row
    # O places at (7, 5) - blocks horizontally
    # X places at (7, 6) - continues horizontal line
    # O places at (7, 7) - blocks horizontally  
    # X places at (7, 8) - continues horizontal line
    # O places at (7, 9) - blocks horizontally
    # X places at (7, 10) - continues horizontal line
    # O places at (7, 11) - blocks horizontally
    # X places at (7, 12) - completes 5-in-a-row
    
    # These coordinates represent a horizontal line starting at row 7
    moves = [
        (7, 0), (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 10), (7, 11), (7, 12)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()