"""
Collision detection module for the Python Snake Game.

This module provides functionality to detect collisions between game elements,
such as the snake and food, or the snake and walls.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection logic for the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: The width of the game board in pixels
            board_height: The height of the game board in pixels
        """
        self._board_width = board_width
        self._board_height = board_height

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head has collided with any wall.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if the snake's head is outside the board boundaries, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside board boundaries
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return True
        return False

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        return snake.is_colliding_with_self()

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position