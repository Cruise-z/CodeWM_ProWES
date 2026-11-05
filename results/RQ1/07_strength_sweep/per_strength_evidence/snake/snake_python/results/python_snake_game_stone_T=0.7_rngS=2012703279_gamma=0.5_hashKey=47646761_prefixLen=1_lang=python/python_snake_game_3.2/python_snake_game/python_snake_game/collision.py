"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-body collisions, boundary collisions, and food collisions.
    """

    def __init__(self, board_width: int = 800, board_height: int = 600):
        """
        Initialize the collision detector with board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height

    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if collision with boundary occurred, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the board boundaries
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return True
            
        return False

    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Get the snake head position
        head = snake.head
        
        # Check if head collides with any body segment
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position