"""Main entry point for the brick breaker game."""

from brick_breaker.game import Game


def main() -> str:
    """Run the brick breaker game.
    
    Returns:
        str: The result of the game run.
    """
    game = Game()
    return game.run()


if __name__ == "__main__":
    main()