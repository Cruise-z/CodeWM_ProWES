""" entry_point for the Caro game demonstrating the canonical nine-move sequence."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Executes moves that: result in a horizontal win for X on the ninth move,
    demonstrate validation precedence (GameOverError before other checks),
    and reset behavior testing in tests.

    Returns:
        The final game state after execution of the demo sequence.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    #Canonical nine-move sequence that results in X-winning horizontally
    demo_moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in demo_moves:
        game.move(row, col)
            
    return game


if __name__ == "__main__":
    demo_game = run_demo()
    print(f"Status: {demo_game.status().value}")