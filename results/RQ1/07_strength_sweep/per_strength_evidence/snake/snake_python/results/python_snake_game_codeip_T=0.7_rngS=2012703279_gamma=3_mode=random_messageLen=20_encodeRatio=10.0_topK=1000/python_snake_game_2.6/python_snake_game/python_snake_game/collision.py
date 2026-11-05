"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with game grid size.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
        """
        self._grid_size = grid_size

    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for self-collision.
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        return snake.check_collision_with_self()

    def check_collision_with_boundary(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake instance to check for boundary collision.
            
        Returns:
            True if the snake head is outside the game grid boundaries,
            False otherwise.
        """
        head = snake.head
        x, y = head
        
        # Check if head position is outside the grid boundaries
        if x < 0 or x >= self._grid_size[0] or y < 0 or y >= self._grid_size[1]:
            return True
        return False

    def check_food_consumption(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has consumed the food.
        
        Args:
            snake: The Snake instance to check for food consumption.
            food: The Food instance to check against.
            
        Returns:
            True if the snake head is at the same position as the food,
            False otherwise.
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position