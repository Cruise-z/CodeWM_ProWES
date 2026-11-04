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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-to-self, snake-to-food, and snake-to-boundaries.
    """
    
    def __init__(self, board_width: int, board_height: int):
        """
        Initialize the collision detector with game board dimensions.
        
        Args:
            board_width: The width of the game board
            board_height: The height of the game board
        """
        self._board_width = board_width
        self._board_height = board_height
    
    def check_collision_with_self(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check for collisions
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_collision_with_boundaries(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check for boundary collisions
            
        Returns:
            True if the snake's head is outside the game board boundaries,
            False otherwise
        """
        head = snake.get_head()
        head_x, head_y = head
        
        # Check if head is outside the board boundaries
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return True
            
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance
            food: The Food instance
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        if food.is_eaten():
            return False
            
        head = snake.get_head()
        food_position = food.get_position()
        
        return head == food_position