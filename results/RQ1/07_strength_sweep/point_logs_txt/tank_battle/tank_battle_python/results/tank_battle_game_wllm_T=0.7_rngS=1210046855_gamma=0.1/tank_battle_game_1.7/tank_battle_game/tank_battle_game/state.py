"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state including scores, rounds, and game progress.
"""

class State:
    """Manages the overall game state and updates it according to game rules."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values like score, round number, and game status.
        """
        self._score = 0
        self._round_number = 1
        self._game_over = False
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically update scores, check win/lose conditions,
        and manage game progression such as round transitions.
        """
        # In a real implementation, this would update game state
        # based on recent events like collisions, player actions, etc.
        pass
    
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
            int: The current round number in the game.
        """
        return self._round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game has ended, False otherwise.
        """
        return self._game_over
    
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score (int): The new score to set.
        """
        self._score = score
    
    def set_round_number(self, round_number: int) -> None:
        """
        Set the current round number.
        
        Args:
            round_number (int): The new round number to set.
        """
        self._round_number = round_number
    
    def set_game_over(self, game_over: bool) -> None:
        """
        Set the game over status.
        
        Args:
            game_over (bool): True if the game should end, False otherwise.
        """
        self._game_over = game_over