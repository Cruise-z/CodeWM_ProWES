"""Main entry point for the brick breaker game."""

from brick_breaker.game import Game


def main() -> str:
    """Run the brick breaker game.
    
    Returns:
        str: A success message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game completed successfully"


if __name__ == "__main__":
    main()