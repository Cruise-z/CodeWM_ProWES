"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection logic for the snake game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a given position collides with the game boundaries.
        
        Args:
            position: A tuple (x, y) representing the position to check.
            
        Returns:
            bool: True if the position is outside the grid boundaries, False otherwise.
        """
        x, y = position
        return x < 0 or x >= self._grid_width or y < 0 or y >= self._grid_height
    
    def check_snake_collision(self, snake: Snake, position: Tuple[int, int] = None) -> bool:
        """
        Check if a given position collides with the snake's body.
        
        Args:
            snake: The Snake instance to check collisions against.
            position: Optional position to check. If None, uses snake's head position.
            
        Returns:
            bool: True if the position collides with the snake, False otherwise.
        """
        if position is None:
            position = snake.head
            
        return snake.check_collision(position)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head collides with any part of its body.
        
        Args:
            snake: The Snake instance to check for self-collision.
            
        Returns:
            bool: True if the snake collides with itself, False otherwise.
        """
        return snake.check_self_collision()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            bool: True if the snake head is at the same position as the food, False otherwise.
        """
        return food.check_eaten(snake.head)
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Perform all collision checks including wall, self, and food collisions.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            bool: True if any collision occurred, False otherwise.
        """
        # Check wall collision
        if self.check_wall_collision(snake.head):
            return True
            
        # Check self collision
        if self.check_self_collision(snake):
            return True
            
        # Check food collision (this would be handled separately in game logic)
        # but we include it here for completeness of collision detection
        if self.check_food_collision(snake, food):
            return False  # Eating food is not considered a collision
            
        return False