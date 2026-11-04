"""
Game state update module for the tank battle game.

This module implements the game state management logic,
which is a pure rule implementation in the game domain.
"""

from typing import Dict, Any


class State:
    """
    Game state manager for the tank battle game.
    
    This class handles the tracking and updating of game state variables
    such as scores, round information, and game status.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state with default values.
        
        Sets up the initial game state including score, round number,
        and game status flags.
        """
        self._score: int = 0
        self._round_number: int = 1
        self._game_over: bool = False
        self._winner: str = ""
        self._additional_data: Dict[str, Any] = {}
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method would typically check for win/lose conditions,
        update scores, advance rounds, or modify game status flags
        based on the current state of the game objects.
        """
        # In a more complex implementation, this would contain
        # logic to update game state based on collisions, scoring,
        # or other game events
        
        # For now, we'll just increment the round number
        self._round_number += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self._score
    
    def set_score(self, score: int) -> None:
        """
        Set the game score.
        
        Args:
            score: The new score to set.
        """
        self._score = score
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self._round_number
    
    def set_round_number(self, round_number: int) -> None:
        """
        Set the current round number.
        
        Args:
            round_number: The new round number to set.
        """
        self._round_number = round_number
    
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
            game_over: True to mark game as over, False otherwise.
        """
        self._game_over = game_over
    
    def get_winner(self) -> str:
        """
        Get the winner of the game.
        
        Returns:
            str: The name or identifier of the winning player/team.
        """
        return self._winner
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team.
        """
        self._winner = winner
    
    def get_additional_data(self) -> Dict[str, Any]:
        """
        Get additional game data.
        
        Returns:
            Dict[str, Any]: Dictionary containing additional game state data.
        """
        return self._additional_data
    
    def set_additional_data(self, data: Dict[str, Any]) -> None:
        """
        Set additional game data.
        
        Args:
            data: Dictionary containing additional game state data to set.
        """
        self._additional_data = data
    
    def add_additional_data(self, key: str, value: Any) -> None:
        """
        Add or update a piece of additional game data.
        
        Args:
            key: The key for the data entry.
            value: The value to store under the given key.
        """
        self._additional_data[key] = value