"""
Game state management module for the tank battle game.

This module implements the State class which handles game state updates
including initialization, tracking game progress, and finalization.
"""

from typing import Optional


class State:
    """Manages the overall game state including initialization, progression, and finalization."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_over: bool = False
        self._score: int = 0
        self._round_number: int = 1
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of a game session.
        
        Sets up initial game conditions such as score, round number, and game status.
        """
        self._game_over = False
        self._score = 0
        self._round_number = 1
        
    def is_game_over(self) -> bool:
        """Check if the current game session has ended.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
        
    def update(self) -> None:
        """Update the game state after an event occurs.
        
        This method would typically increment score, update round information,
        or handle other state changes that occur during gameplay.
        """
        # Increment score when an event occurs (e.g., successful hit)
        self._score += 10
        
        # In a more complex game, this could handle round progression
        # For now, we just update the score
        
    def finalize(self) -> None:
        """Finalize the game state at the end of a game session.
        
        Performs cleanup operations and prepares final game results.
        """
        self._game_over = True
        # In a more complex game, this might save high scores or display results
        
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
        
    def get_round_number(self) -> int:
        """Get the current round number.
        
        Returns:
            int: The current round number in the game.
        """
        return self._round_number
        
    def set_score(self, score: int) -> None:
        """Set the game score to a specific value.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score
        
    def set_round_number(self, round_number: int) -> None:
        """Set the current round number.
        
        Args:
            round_number (int): The new round number to set.
        """
        self._round_number = round_number
        
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over status.
        
        Args:
            game_over (bool): True if the game should end, False otherwise.
        """
        self._game_over = game_over