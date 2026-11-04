"""
Game state update module for the tank battle game.

This module implements the State class with methods to update
the overall game state based on events and interactions.
"""

class State:
    """Handles game state updates for the battle game."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up the initial state of the game including score,
        round information, and game status.
        """
        self.score: int = 0
        self.round: int = 1
        self.game_over: bool = False
        self.winner: str = ""
    
    def update(self) -> None:
        """
        Update the game state based on recent events.
        
        This method would handle updating scores, checking win/lose conditions,
        managing rounds, and other state changes that occur during gameplay.
        """
        # In a real implementation, this would contain logic to
        # update game state based on recent events
        # For now, we'll just increment the round counter
        self.round += 1
    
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
        return self.round
    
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
    
    def reset(self) -> None:
        """
        Reset the game state to initial values.
        
        This method resets all game state variables to their default values
        to prepare for a new game session.
        """
        self.score = 0
        self.round = 1
        self.game_over = False
        self.winner = ""