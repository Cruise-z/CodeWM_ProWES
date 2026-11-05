"""
Game state update module for the tank battle game.

This module implements the logic for updating the game state during each frame.
"""

from typing import Dict, Any


class State:
    """Manages the overall game state and updates it accordingly."""
    
    def __init__(self) -> None:
        """Initialize the game state manager."""
        self._game_data: Dict[str, Any] = {
            'score': 0,
            'level': 1,
            'lives': 3,
            'game_over': False,
            'winner': None
        }
    
    def update(self) -> None:
        """Update the game state based on current conditions.
        
        This method would typically handle scoring, level progression,
        win/lose conditions, and other game state changes.
        """
        # In a more complex implementation, this would contain logic
        # for updating game statistics and conditions
        pass
    
    def get_state(self) -> Dict[str, Any]:
        """Get the current game state.
        
        Returns:
            A dictionary containing all game state information
        """
        return self._game_data.copy()
    
    def set_score(self, score: int) -> None:
        """Set the current game score.
        
        Args:
            score: The new score value
        """
        self._game_data['score'] = score
    
    def increment_score(self, points: int) -> None:
        """Increment the game score by specified points.
        
        Args:
            points: Number of points to add to the score
        """
        self._game_data['score'] += points
    
    def get_score(self) -> int:
        """Get the current game score.
        
        Returns:
            The current score
        """
        return self._game_data['score']
    
    def set_level(self, level: int) -> None:
        """Set the current game level.
        
        Args:
            level: The new level number
        """
        self._game_data['level'] = level
    
    def get_level(self) -> int:
        """Get the current game level.
        
        Returns:
            The current level number
        """
        return self._game_data['level']
    
    def set_lives(self, lives: int) -> None:
        """Set the number of remaining lives.
        
        Args:
            lives: The number of lives remaining
        """
        self._game_data['lives'] = lives
    
    def decrement_lives(self) -> None:
        """Decrement the number of remaining lives by one."""
        if self._game_data['lives'] > 0:
            self._game_data['lives'] -= 1
    
    def get_lives(self) -> int:
        """Get the number of remaining lives.
        
        Returns:
            The number of lives remaining
        """
        return self._game_data['lives']
    
    def set_game_over(self, game_over: bool) -> None:
        """Set the game over status.
        
        Args:
            game_over: True if the game is over, False otherwise
        """
        self._game_data['game_over'] = game_over
    
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_data['game_over']
    
    def set_winner(self, winner: str) -> None:
        """Set the winner of the game.
        
        Args:
            winner: The name or identifier of the winning player/team
        """
        self._game_data['winner'] = winner
    
    def get_winner(self) -> str:
        """Get the winner of the game.
        
        Returns:
            The name or identifier of the winning player/team
        """
        return self._game_data['winner']