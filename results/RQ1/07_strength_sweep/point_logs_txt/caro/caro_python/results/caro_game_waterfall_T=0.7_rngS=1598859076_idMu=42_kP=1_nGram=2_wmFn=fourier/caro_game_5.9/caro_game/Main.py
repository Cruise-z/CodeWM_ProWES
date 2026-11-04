"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from .caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game.

    This function performs exactly the sequence required by the specification:
    - Initializes a 15x15 board with X starting first
    - Plays nine moves forming a horizontal winning line for X
    - Prints the final game status once (e.g., 'Status: X_WON')
    - Exits after one print statement

    Returns:
        The CaroGame instance after executing the demo sequence.

    Raises:
        GameOverError: Should not be raised as the demo sequence respects
                       the turn logic and win condition
    """
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame()

    # Define the exact canonical nine-move sequence to produce horizontal win for X
    moves = [
        (7, 2),  # X first
        (6, 2),  # O second
        (7, 3),  # X third
        (6, 3),  # O fourth
        (7, 4),  # X fifth
        (6, 4),  # O sixth
        (7, 5),  # X seventh
        (6, 5),  # O eighth
        (7, 6),  # X ninth - causes win
    ]
    
    # Play the sequence until the last move is completed  
    for i, (row, col) in enumerate(moves):
        game.move(row, col)

    # Output only a single status line as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()