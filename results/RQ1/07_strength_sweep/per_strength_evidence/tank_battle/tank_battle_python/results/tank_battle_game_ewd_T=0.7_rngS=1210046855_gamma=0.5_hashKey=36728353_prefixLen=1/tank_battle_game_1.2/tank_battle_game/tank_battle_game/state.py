"""
Game state update module for the tank battle game.

This module implements the State class which handles game state updates
and management during the game lifecycle.
"""

class State:
    """Manages the game state updates and tracking."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state with default values.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1
    
    def update(self) -> None:
        """
        Update the game state based on current conditions.
        
        This method handles updating various game state variables
        such as score, round number, and game over conditions.
        """
        # In a real implementation, this would contain state update logic
        # such as incrementing score, checking win/lose conditions, etc.
        # For now, we'll just ensure the state remains consistent
        pass
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def get_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self._game_over
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number in the game.
        """
        return self._round_number