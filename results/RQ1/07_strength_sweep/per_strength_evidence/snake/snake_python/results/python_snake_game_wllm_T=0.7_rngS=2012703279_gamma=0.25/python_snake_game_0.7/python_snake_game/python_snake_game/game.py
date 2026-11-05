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
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        try:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            if Collision.check_collision(
                self._snake, 
                self._food, 
                self._grid_width, 
                self._grid_height
            ):
                # Handle collision (game over or food consumption)
                if self._snake.head == self._food.position:
                    # Snake ate food
                    self._snake.grow()
                    self._food.generate_food()
                    self._score += 1
                else:
                    # Snake hit something (wall or itself)
                    self._game_over = True
                    
            return "success"
        except Exception as e:
            print(f"An error occurred during game execution: {e}")
            return "error"
            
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
        
    def reset_game(self) -> str:
        """
        Reset the game state to initial conditions.
        
        Returns:
            str: Status message indicating success.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._score = 0
        self._game_over = False
        return "success"
        
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating success.
        """
        return self._snake.change_direction(direction)