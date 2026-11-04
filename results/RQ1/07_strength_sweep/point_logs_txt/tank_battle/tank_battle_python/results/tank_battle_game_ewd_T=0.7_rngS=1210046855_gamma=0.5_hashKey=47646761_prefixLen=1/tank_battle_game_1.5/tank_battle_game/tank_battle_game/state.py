"""
Game state update module for the tank battle game.

This module implements the game state management logic,
including tracking game status and updating game conditions.
"""

from typing import List, Tuple


class State:
    """
    Game state class for managing the overall game conditions and status.
    
    This class handles game state updates, including tracking whether the game
    should continue running and managing game-specific parameters.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._running = True
        self._score = 0
        self._round = 1

    def update(self) -> None:
        """
        Update the game state.
        
        This method performs all necessary state updates for each game tick,
        including score tracking and round management.
        """
        # In a more complex implementation, this could handle:
        # - Score updates
        # - Round progression
        # - Game over conditions
        # For now, we'll just ensure the game continues running
        pass

    def is_running(self) -> bool:
        """
        Check if the game is still running.
        
        Returns:
            True if the game should continue, False if it should stop
        """
        return self._running

    def set_running(self, running: bool) -> None:
        """
        Set the running state of the game.
        
        Args:
            running: New running state (True to continue, False to stop)
        """
        self._running = running

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score

    def add_score(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points: Number of points to add
        """
        self._score += points

    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._round

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round += 1