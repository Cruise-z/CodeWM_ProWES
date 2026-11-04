"""
Collision detection implementation for the Python Snake Game.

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
    including snake-food, snake-boundary, and snake-self collisions.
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
    
    def check_snake_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        snake_head = snake.get_head()
        food_position = food.get_position()
        return snake_head == food_position
    
    def check_snake_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if the snake's head is outside the game board boundaries,
            False otherwise
        """
        head_x, head_y = snake.get_head()
        
        # Check if head is outside the board boundaries
        if (head_x < 0 or head_x >= self._board_width or 
            head_y < 0 or head_y >= self._board_height):
            return True
        return False
    
    def check_snake_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collision conditions.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if any collision has occurred, False otherwise
        """
        return (
            self.check_snake_boundary_collision(snake) or
            self.check_snake_self_collision(snake) or
            self.check_snake_food_collision(snake, food)
        )