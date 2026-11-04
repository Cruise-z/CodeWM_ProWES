"""
Game state management module for the tank battle game.

This module implements the game state update logic, including initialization
and game over conditions.
"""

class State:
    """Manages the overall game state and updates."""

    def __init__(self) -> None:
        """Initialize the game state."""
        self._game_over: bool = False
        self._score: int = 0

    def initialize(self) -> None:
        """
        Initialize the game state.

        Sets up initial game conditions such as score and game over status.
        """
        self._game_over = False
        self._score = 0

    def is_game_over(self) -> bool:
        """
        Check if the game is over.

        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over

    def update(self) -> None:
        """
        Update the game state.

        This method is called when events occur that affect the game state,
        such as collisions. It increments the score and checks for game over conditions.
        """
        # Increment the score when an event occurs (e.g., successful hit)
        self._score += 1
        
        # Example game over condition: if score reaches a certain threshold
        # In a more complex game, this might be based on tank health or time
        if self._score >= 10:
            self._game_over = True