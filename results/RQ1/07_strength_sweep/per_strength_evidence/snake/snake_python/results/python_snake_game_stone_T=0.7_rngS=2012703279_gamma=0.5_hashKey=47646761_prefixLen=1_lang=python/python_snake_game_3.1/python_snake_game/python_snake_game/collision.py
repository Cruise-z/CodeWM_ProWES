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
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: Width of the game board
            board_height: Height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            
        Returns:
            str: Type of collision ("NONE", "SELF", "BOUNDARY", "FOOD")
        """
        # Check if snake head hits boundary
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return "BOUNDARY"
        
        # Check if snake head collides with any body segment
        segments = snake.segments
        if len(segments) > 1:
            for i, segment in enumerate(segments[1:], 1):
                if head_x == segment[0] and head_y == segment[1]:
                    return "SELF"
        
        # Check if snake head collides with food
        food_x, food_y = food.position
        if head_x == food_x and head_y == food_y:
            return "FOOD"
        
        return "NONE"