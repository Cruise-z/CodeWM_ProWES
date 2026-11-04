"""
Main entry point for the brick breaker game.

This module serves as the runtime bootstrap for the game,
initializing the game instance and running the main loop.
"""

from brick_breaker.game import Game


def main() -> str:
    """
    Run the brick breaker game.

    Returns:
        str: A message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game completed"


if __name__ == "__main__":
    main()