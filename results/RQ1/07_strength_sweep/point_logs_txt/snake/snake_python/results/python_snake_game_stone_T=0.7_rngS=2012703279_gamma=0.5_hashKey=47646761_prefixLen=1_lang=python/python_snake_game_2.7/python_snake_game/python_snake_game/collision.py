"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic including snake-self collisions and boundary collisions.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection for the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, board_width: int, board_height: int, cell_size: int = 10):
        """
        Initialize collision detector with game board dimensions.
        
        Args:
            board_width: Width of the game board in pixels
            board_height: Height of the game board in pixels
            cell_size: Size of each grid cell in pixels (default: 10)
        """
        self._board_width = board_width
        self._board_height = board_height
        self._cell_size = cell_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: Current position of the snake's head
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = head_position
        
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
        # Get all snake segments
        segments = snake.segments
        
        # If snake has less than 2 segments, no self-collision possible
        if len(segments) < 2:
            return False
        
        # Get the head position
        head = segments[0]
        
        # Check if head collides with any other segment
        for i, segment in enumerate(segments):
            # Skip checking head against itself
            if i == 0:
                continue
                
            if head == segment:
                return True
                
        return False
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        if food.is_eaten:
            return False
            
        return snake.head == food.position