"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """
    Game state management system for the tank battle game.
    
    This class encapsulates all game state management logic including
    tracking scores, game progress, and other stateful information.
    """
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up initial game state values including score and game status.
        """
        self._score: int = 0
        self._game_over: bool = False
        self._round_number: int = 1
        self._game_data: Dict[str, Any] = {}
    
    def update(self) -> None:
        """
        Update the game state based on current game conditions.
        
        This method should be called each frame or game tick to
        process any state changes that occur during gameplay.
        """
        # In a more complex implementation, this might:
        # - Update scores based on recent events
        # - Check win/lose conditions
        # - Manage round transitions
        # - Update UI elements
        
        # For now, we'll just ensure the state is consistent
        self._validate_state()
    
    def _validate_state(self) -> None:
        """
        Validate the current game state to ensure consistency.
        
        Internal method to perform basic validation of game state values.
        """
        # Ensure score doesn't go below zero
        if self._score < 0:
            self._score = 0
        
        # Ensure round number is at least 1
        if self._round_number < 1:
            self._round_number = 1
    
    def increment_score(self, points: int) -> None:
        """
        Increment the game score by specified points.
        
        Args:
            points (int): Number of points to add to the score.
        """
        self._score += points
    
    def set_game_over(self, over: bool) -> None:
        """
        Set the game over flag.
        
        Args:
            over (bool): True to mark game as over, False otherwise.
        """
        self._game_over = over
    
    def next_round(self) -> None:
        """
        Advance to the next round.
        """
        self._round_number += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current game score.
        """
        return self._score
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
    
    def get_round_number(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: Current round number.
        """
        return self._round_number
    
    def set_game_data(self, key: str, value: Any) -> None:
        """
        Store arbitrary game data.
        
        Args:
            key (str): Key for the data entry.
            value (Any): Value to store.
        """
        self._game_data[key] = value
    
    def get_game_data(self, key: str) -> Optional[Any]:
        """
        Retrieve stored game data.
        
        Args:
            key (str): Key for the data entry to retrieve.
            
        Returns:
            Optional[Any]: Stored value or None if key doesn't exist.
        """
        return self._game_data.get(key)
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        """
        self._score = 0
        self._game_over = False
        self._round_number = 1
        self._game_data.clear()