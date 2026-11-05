"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Manages the overall game state and flow.
    
    This class orchestrates the game components including snake movement,
    food generation, and collision checking.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with a specified grid size.
        
        Args:
            grid_size: Dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._score = 0
        self._game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # In a real implementation, this would contain the main game loop
        # with pygame event handling, rendering, etc.
        # For this exercise, we'll keep it simple and just return None
        # to indicate successful execution
        
        # Simulate a basic game flow
        self._snake.move()
        self._check_collisions()
        self._check_food_consumption()
        
        return None
        
    def _check_collisions(self) -> None:
        """Check for collisions between snake and boundaries/walls."""
        if Collision.check_collision(self._snake, self._food, self._grid_size):
            self._game_over = True
            
    def _check_food_consumption(self) -> None:
        """Check if the snake has consumed the food and update accordingly."""
        if Collision.check_food_consumption(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food()
            
    def get_score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score.
        """
        return self._score
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
        
    def get_snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The Snake instance.
        """
        return self._snake
        
    def get_food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The Food instance.
        """
        return self._food