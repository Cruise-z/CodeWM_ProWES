"""Entry point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Run the canonical nine-move demonstration sequence.
    
    Executes a fixed sequence of moves that results in a horizontal win for 
    the first player (X) on the ninth move. The game state is returned 
    after all moves have been processed.

    Returns:
        A CaroGame instance in the final state (X_WON).
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to X winning horizontally
    # These moves are chosen to create a line of 5 X's in the top row
    moves = [
        (0, 0),  # X
        (1, 0),  # O  
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins here
    ]
    
    # Execute the moves sequentially
    for row, col in moves:
        game.move(row, col)
    
    # Print final game status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()