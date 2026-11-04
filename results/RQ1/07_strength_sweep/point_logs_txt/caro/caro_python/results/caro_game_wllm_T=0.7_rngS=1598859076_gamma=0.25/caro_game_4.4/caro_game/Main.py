"""Entry point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration sequence.
    
    Executes a fixed sequence of moves that results in a horizontal win for Player X
    on the ninth move. The board is initialized with default size (15) and Player X
    starting first.
    
    Returns:
        The game instance in its final state after the demo sequence.
    """
    # Construct the game with default parameters
    game = CaroGame()
    
    # Canonical sequence: Player X goes first, followed by Player O, alternating
    # The sequence is chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X - Creates a line of 5 in a horizontal direction
    ]
    
    # Execute the moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print final state exactly once
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()