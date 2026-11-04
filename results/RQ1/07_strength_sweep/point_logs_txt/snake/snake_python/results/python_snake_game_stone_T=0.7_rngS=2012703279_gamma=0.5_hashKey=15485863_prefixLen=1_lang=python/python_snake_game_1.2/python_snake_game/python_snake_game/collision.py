"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the Collision handler with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collisions.
            
        Returns:
            True if the snake's head has collided with any body segment, False otherwise.
        """
        return snake.check_collision_with_self()
    
    def check_collision_with_boundaries(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collisions.
            
        Returns:
            True if the snake's head is outside the grid boundaries, False otherwise.
        """
        head_x, head_y = snake.head
        
        # Check if head is outside grid boundaries
        return (
            head_x < 0 or 
            head_x >= self._grid_width or 
            head_y < 0 or 
            head_y >= self._grid_height
        )
    
    def check_food_consumption(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise.
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position