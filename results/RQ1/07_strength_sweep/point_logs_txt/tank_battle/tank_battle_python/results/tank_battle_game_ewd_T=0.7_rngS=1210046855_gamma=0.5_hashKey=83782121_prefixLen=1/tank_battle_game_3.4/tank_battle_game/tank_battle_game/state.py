"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

class State:
    """Manages the overall game state including scores, rounds, and game progress."""

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._score = 0
        self._round_number = 1
        self._game_over = False

    def update(self) -> None:
        """
        Update the game state.
        
        This method handles the logic for updating game state variables
        such as score, round progression, and game end conditions.
        """
        # In a more complex implementation, this might update scores,
        # check win/lose conditions, or manage round transitions.
        # For this basic implementation, we'll just increment the round number.
        self._round_number += 1

    @property
    def score(self) -> int:
        """Get the current game score."""
        return self._score

    @property
    def round_number(self) -> int:
        """Get the current round number."""
        return self._round_number

    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over

    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score: The new score value
        """
        self._score = score

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over: True if game should end, False otherwise
        """
        self._game_over = game_over