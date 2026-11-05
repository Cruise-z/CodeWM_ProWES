"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake
    and various game elements like food, walls, and itself.
    """
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a position collides with the game boundary walls.
        
        Args:
            position: Tuple (x, y) representing the position to check.
            
        Returns:
            True if the position is outside the grid boundaries, False otherwise.
        """
        x, y = position
        return (x < 0 or x >= self._grid_width or 
                y < 0 or y >= self._grid_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake collides with itself.
        
        Args:
            snake: The Snake instance to check for self-collision.
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise.
        """
        head = snake.head
        collision_positions = snake.get_collision_positions()
        return head in collision_positions
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake instance to check for food collision.
            food: The Food instance to check against.
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise.
        """
        return snake.head == food.position