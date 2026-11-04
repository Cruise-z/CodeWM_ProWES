"""
Game state update module for the tank battle game.

This module implements the State class with methods to update
the game state based on events and interactions.
"""

class State:
    """Handles game state updates for the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial game state including score, round information,
        and game status flags.
        """
        self.score: int = 0
        self.round_number: int = 1
        self.game_over: bool = False
        self.winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on current events.
        
        This method would handle updating scores, checking win/lose conditions,
        managing round transitions, and other state-related logic.
        """
        # In a real implementation, this would contain logic to
        # update game state based on recent events
        # For now, we'll just increment the round number as a simple example
        self.round_number += 1
    
    def get_score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: The current score of the game.
        """
        return self.score
    
    def get_round(self) -> int:
        """
        Get the current round number.
        
        Returns:
            int: The current round number.
        """
        return self.round_number
    
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise.
        """
        return self.game_over
    
    def set_winner(self, winner: str) -> None:
        """
        Set the winner of the game.
        
        Args:
            winner (str): The name or identifier of the winning player/team.
        """
        self.winner = winner
        self.game_over = True