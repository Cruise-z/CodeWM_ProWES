"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence places X pieces horizontally at rows 7, columns 3-7, then
    places O pieces at rows 7, columns 1-2 to block the horizontal win.
    After the ninth move, X wins by forming 5 in a row.
    
    Returns:
        The game state after nine moves, which should be X_WON.
    """
    # Construct game with default 15x15 board and X starting
    game = CaroGame()
    
    # Canonical nine-move sequence:
    # X places at (7,3), (7,4), (7,5), (7,6), (7,7) - horizontal win
    # O places at (7,1), (7,2) - blocking
    moves = [
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (7, 2),  # O
        (7, 5),  # X
        (7, 0),  # O (blocking on left side)
        (7, 6),  # X
        (6, 0),  # O (blocking on top)
        (7, 7),  # X - wins with 5 in a row!
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")