"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game state and flow."""
    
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
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the game loop
        # For now, we'll just simulate a basic run
        try:
            # Simulate one game tick
            self._update_game_state()
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
            
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checks.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(
            self._snake, 
            self._food, 
            self._grid_width, 
            self._grid_height
        ):
            # Handle collision
            self._handle_collision()
            
    def _handle_collision(self) -> None:
        """
        Handle collision events such as eating food or hitting boundaries.
        """
        # Check if snake ate food
        if self._snake.head == self._food.position:
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        else:
            # Game over condition (snake hit itself or boundary)
            self._game_over = True
            
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            int: Current score.
        """
        return self._score
        
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
        
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The game's snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The game's food instance.
        """
        return self._food