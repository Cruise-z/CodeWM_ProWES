"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game logic and flow."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default settings.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a simple game flow
        try:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if Collision.check_collision(self._snake, self._food, 
                                       self._grid_width, self._grid_height):
                # Handle collision (e.g., grow snake, generate new food)
                self._snake.grow()
                self._food.generate_food()
                
            # Check if game should end (e.g., boundary collision)
            if Collision.check_boundary_collision(self._snake, 
                                                self._grid_width, self._grid_height):
                self._game_over = True
                
            return "Game running successfully"
            
        except Exception as e:
            return f"Error during game execution: {str(e)}"
            
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance.
        """
        return self._food
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over