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
    """Orchestrates the main game loop and interactions."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid size.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(self._snake, self._food)
        self._game_over = False
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # In a real implementation, this would contain the main game loop
        # For now, we'll simulate a basic game flow
        if self._game_over:
            return "game_over"
            
        # Move the snake
        move_result = self._snake.move()
        if move_result != "success":
            return "error"
            
        # Check for collisions
        if self._collision.check_collision():
            self._game_over = True
            return "game_over"
            
        # Check for food collision
        if self._collision.check_food_collision():
            # Grow the snake
            grow_result = self._snake.grow()
            if grow_result != "success":
                return "error"
                
            # Generate new food
            food_result = self._food.generate_food()
            if food_result != "success":
                return "error"
                
        return "success"
        
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake instance.
        """
        return self._snake
        
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food instance.
        """
        return self._food
        
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision instance.
        """
        return self._collision