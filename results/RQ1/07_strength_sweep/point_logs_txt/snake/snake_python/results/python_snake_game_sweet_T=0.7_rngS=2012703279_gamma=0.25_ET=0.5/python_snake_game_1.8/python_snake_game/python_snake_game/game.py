"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the game logic and manages the game state."""
    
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
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
        self._score = 0
    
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
            if self._collision.check_wall_collision(self._snake):
                self._game_over = True
                return "Game over: Snake hit the wall"
            
            if self._collision.check_self_collision(self._snake):
                self._game_over = True
                return "Game over: Snake hit itself"
            
            # Check if snake ate food
            if self._collision.check_food_collision(self._snake, self._food):
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
                
            return "Game running successfully"
            
        except Exception as e:
            return f"Error occurred during game execution: {str(e)}"
    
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
        Reset the game to initial state.
        
        Returns:
            str: Status message indicating successful reset.
        """
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._collision = Collision(self._grid_width, self._grid_height)
        self._game_over = False
        self._score = 0
        return "Game reset successfully"
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> str:
        """
        Change the direction of the snake.
        
        Args:
            direction: Tuple (dx, dy) representing the new direction.
            
        Returns:
            str: Status message indicating direction change result.
        """
        return self._snake.change_direction(direction)