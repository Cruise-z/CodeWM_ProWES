"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

class State:
    """Manages the overall game state and updates it based on game events."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state properties like score, round number,
        and game status.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
    
    def update(self) -> None:
        """
        Update the game state based on current game events.
        
        This method would typically update scores, check win/lose conditions,
        manage round transitions, and handle any state changes that occur
        during gameplay.
        """
        # In a real implementation, this would update the game state
        # based on recent events like collisions, scoring, etc.
        # For now, we'll just increment the round number as a placeholder
        self._round_number += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = game_over
    
    def add_score(self, points: int) -> None:
        """
        Add points to the current score.
        
        Args:
            points (int): Number of points to add to the score.
        """
        self._score += points