"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state.
"""

class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state properties.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1
        
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method would typically update scores, check win/lose conditions,
        and manage round transitions.
        """
        # In a real implementation, this would contain logic to update
        # the game state such as scoring, checking win/lose conditions,
        # and managing game progression
        # For now, we'll just increment the round number
        self._round_number += 1
        
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score.
        """
        return self._score
        
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
        
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over state.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over
        
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number