"""
Game state update module for the tank battle game.

This module implements the State class which handles updating the game state
based on events and conditions during gameplay.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, rounds, and game status."""
    
    def __init__(self, score: int = 0, round_number: int = 1, game_over: bool = False) -> None:
        """
        Initialize the game state.
        
        Args:
            score: Current game score (default: 0)
            round_number: Current round number (default: 1)
            game_over: Flag indicating if the game is over (default: False)
        """
        self.score = score
        self.round_number = round_number
        self.game_over = game_over
    
    def update(self, event: Optional[str] = None, **kwargs: Any) -> None:
        """
        Update the game state based on events or conditions.
        
        Args:
            event: Type of event that occurred (e.g., 'hit', 'miss', 'round_end')
            **kwargs: Additional data related to the event
        """
        if event == 'hit':
            # Increase score when a target is hit
            self.score += kwargs.get('points', 10)
            
        elif event == 'miss':
            # Handle miss event if needed
            pass
            
        elif event == 'round_end':
            # Advance to next round
            self.round_number += 1
            
        elif event == 'game_over':
            # End the game
            self.game_over = True
            
        elif event == 'reset':
            # Reset game state
            self.__init__()
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get current game state as a dictionary.
        
        Returns:
            Dictionary containing current game state values
        """
        return {
            'score': self.score,
            'round_number': self.round_number,
            'game_over': self.game_over
        }
    
    def is_game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            True if game is over, False otherwise
        """
        return self.game_over
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            Current game score
        """
        return self.score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            Current round number
        """
        return self.round_number