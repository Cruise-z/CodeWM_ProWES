"""Entry point for the Caro game demonstration.

This module constructs a CaroGame with default parameters (15x15 board, 
first player is X) and executes the exact canonical nine-move sequence 
that results in an X victory on the horizontal axis, then prints the final 
game status once and exits.
"""

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The finalized game instance with Status.X_WON and Winner = Player.X
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute canonical moves resulting in a horizontal X win:
    # 1st: (7, 4) - X
    game.move(7, 4)
    # 2nd: (7, 3) - O  
    game.move(7, 3)
    # 3rd: (7, 5) - X
    game.move(7, 5)
    # 4th: (7, 2) - O
    game.move(7, 2)
    # 5th: (7, 6) - X
    game.move(7, 6)
    # 6th: (7, 1) - O
    game.move(7, 1)
    # 7th: (7, 7) - X
    game.move(7, 7)
    # 8th: (7, 0) - O  
    game.move(7, 0)
    # 9th: (7, 8) - X -> Wins!
    game.move(7, 8)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")