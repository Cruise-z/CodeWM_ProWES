"""
Main entry point for the brick breaker game.

This module serves as the runtime bootstrap for the game,
initializing the game and running the main loop.
"""

from brick_breaker.game import Game


def main() -> str:
    """
    Main function to start and run the brick breaker game.

    Returns:
        str: A message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game ended"


if __name__ == "__main__":
    main()