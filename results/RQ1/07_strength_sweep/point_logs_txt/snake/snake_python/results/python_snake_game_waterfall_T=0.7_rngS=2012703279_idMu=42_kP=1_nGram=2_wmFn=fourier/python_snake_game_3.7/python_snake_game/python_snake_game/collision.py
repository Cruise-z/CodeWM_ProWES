"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from pygame import Vector2
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, food consumption, and boundary violations.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_size = grid_size
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collisions.
            food: The Food instance (not used in this method but included for interface consistency).
            
        Returns:
            bool: True if collision detected, False otherwise.
        """
        return snake.collides_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Args:
            snake: The Snake instance.
            food: The Food instance.
            
        Returns:
            bool: True if snake head is at the same position as food, False otherwise.
        """
        return snake.head == food.position
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collisions.
            
        Returns:
            bool: True if collision with boundary detected, False otherwise.
        """
        head = snake.head
        return (head.x < 0 or head.x >= self._grid_size[0] or
                head.y < 0 or head.y >= self._grid_size[1])