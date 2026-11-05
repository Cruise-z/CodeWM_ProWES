"""
Game state update module for the tank battle game.

This module implements the game state management logic, including
initialization, updating game state, and determining game over conditions.
"""

from typing import Optional


class State:
    """
    Game state class for managing the overall game progress.
    
    This class handles game initialization, state updates, and determines
    when the game should end based on win/lose conditions.
    """

    def __init__(self) -> None:
        """Initialize the game state with default parameters."""
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1

    def initialize(self) -> None:
        """
        Initialize the game state at the beginning of a new game.
        
        This method sets up the initial state values for a fresh game session.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1

    def update(self) -> None:
        """
        Update the game state during each frame of the game loop.
        
        This method handles any state changes that occur during gameplay,
        such as scoring or round progression.
        """
        # In a more complex implementation, this could handle:
        # - Score updates
        # - Round progression
        # - Win/lose condition checks
        pass

    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over

    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over flag.
        
        Args:
            game_over: Boolean indicating if the game should end
        """
        self._game_over = game_over

    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current score value
        """
        return self._score

    def add_score(self, points: int) -> None:
        """
        Add points to the current game score.
        
        Args:
            points: Number of points to add to the score
        """
        self._score += points

    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self._round_number

    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1