"""
Game state update module for the tank battle game.

This module implements the game state management logic including
initialization, updating, and checking game over conditions.
"""

from typing import Optional


class State:
    """
    Game state class for managing the overall game progress.
    
    This class handles game initialization, state updates, and determines
    when the game should end.
    """

    def __init__(self, max_rounds: int = 1000) -> None:
        """
        Initialize the game state with optional maximum rounds.
        
        Args:
            max_rounds: Maximum number of rounds before game ends (default: 1000)
        """
        self._max_rounds: int = max_rounds
        self._current_round: int = 0
        self._game_over: bool = False

    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of the game.
        
        Resets round counter and game over flag.
        """
        self._current_round = 0
        self._game_over = False

    def update(self) -> None:
        """
        Update the game state for the current round.
        
        Increments the round counter and checks if the game should end.
        """
        self._current_round += 1
        
        # Check if maximum rounds have been reached
        if self._current_round >= self._max_rounds:
            self._game_over = True

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def get_current_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._current_round

    def get_max_rounds(self) -> int:
        """
        Get the maximum number of rounds allowed.
        
        Returns:
            Maximum rounds setting
        """
        return self._max_rounds

    def set_game_over(self, game_over: bool) -> None:
        """
        Manually set the game over state.
        
        Args:
            game_over: New game over status
        """
        self._game_over = game_over