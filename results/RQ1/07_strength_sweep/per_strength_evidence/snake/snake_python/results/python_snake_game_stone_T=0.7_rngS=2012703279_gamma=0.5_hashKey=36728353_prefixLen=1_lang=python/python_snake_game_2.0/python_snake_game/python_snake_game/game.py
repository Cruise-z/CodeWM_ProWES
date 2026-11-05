"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """Orchestrates the game lifecycle and manages game state."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the game with default settings.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        self._update_game_state()
        return None
        
    def _update_game_state(self) -> None:
        """
        Update the game state for one iteration.
        
        This method handles snake movement, collision checking, and
        food generation when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_wall_collision(self._snake):
            self._game_over = True
            return
            
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Generate new food
            self._food.generate_food()
            
    def get_snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake instance
        """
        return self._snake
        
    def get_food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food instance
        """
        return self._food
        
    def get_collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detector instance
        """
        return self._collision
        
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            bool: True if the game is over, False otherwise
        """
        return self._game_over