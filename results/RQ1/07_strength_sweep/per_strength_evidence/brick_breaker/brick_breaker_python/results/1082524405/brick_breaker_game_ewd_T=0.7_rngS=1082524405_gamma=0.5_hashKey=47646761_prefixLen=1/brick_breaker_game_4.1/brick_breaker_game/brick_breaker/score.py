"""
Score tracking and game end conditions for the Brick Breaker game.

This module manages the player's score and determines win/lose conditions
based on the number of bricks destroyed and lives remaining.
"""

from typing import Optional


class Score:
    """
    Tracks the player's score and game status in the Brick Breaker game.
    
    This class handles updating the score when bricks are destroyed,
    checking for win/lose conditions, and managing the game's end state.
    """

    def __init__(self, initial_value: int = 0) -> None:
        """
        Initialize the score tracker.
        
        Args:
            initial_value: Starting score value (default: 0)
        """
        self._value = initial_value
        self._lives = 3
        self._game_won = False
        self._game_lost = False

    @property
    def value(self) -> int:
        """
        Get the current score value.
        
        Returns:
            Current score as an integer
        """
        return self._value

    @property
    def lives(self) -> int:
        """
        Get the number of lives remaining.
        
        Returns:
            Number of lives as an integer
        """
        return self._lives

    @property
    def game_won(self) -> bool:
        """
        Check if the game has been won.
        
        Returns:
            True if game is won, False otherwise
        """
        return self._game_won

    @property
    def game_lost(self) -> bool:
        """
        Check if the game has been lost.
        
        Returns:
            True if game is lost, False otherwise
        """
        return self._game_lost

    def update(self, destroyed_brick: Optional[object] = None) -> None:
        """
        Update the score based on destroyed bricks.
        
        Args:
            destroyed_brick: The brick that was destroyed (optional)
        """
        # For simplicity, each brick gives 10 points
        # In a more complex implementation, different brick types
        # could have different point values
        self._value += 10

    def lose_life(self) -> None:
        """
        Decrease the player's lives by one.
        
        This method should be called when the ball goes below the paddle.
        """
        self._lives -= 1
        if self._lives <= 0:
            self._game_lost = True

    def check_win_condition(self, bricks: list) -> None:
        """
        Check if all bricks have been destroyed and the player has won.
        
        Args:
            bricks: List of all bricks in the game
        """
        # Count non-destroyed bricks
        remaining_bricks = [brick for brick in bricks if not brick.destroyed]
        
        # If no bricks remain, player has won
        if len(remaining_bricks) == 0:
            self._game_won = True

    def reset(self) -> None:
        """
        Reset the score and game state to initial values.
        """
        self._value = 0
        self._lives = 3
        self._game_won = False
        self._game_lost = False