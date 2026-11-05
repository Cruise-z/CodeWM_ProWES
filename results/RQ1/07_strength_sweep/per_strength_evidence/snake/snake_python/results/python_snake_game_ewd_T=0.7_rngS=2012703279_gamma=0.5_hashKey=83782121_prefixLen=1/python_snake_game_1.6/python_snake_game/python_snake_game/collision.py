"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurred
            - "food" if the snake ate the food
            - "wall" if the snake hit a wall
            - "self" if the snake collided with itself
        """
        # Check collision with food
        if self._check_food_collision(snake, food):
            return "food"
        
        # Check collision with walls
        if self._check_wall_collision(snake):
            return "wall"
        
        # Check collision with self
        if self._check_self_collision(snake):
            return "self"
        
        return "none"
    
    def _check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head collides with the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if snake head and food position match, False otherwise
        """
        head_position = snake.get_head_position()
        food_position = food.get_position()
        return head_position == food_position
    
    def _check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head hits any of the screen boundaries.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if snake head is outside screen boundaries, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        
        return False
    
    def _check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if snake head collides with body, False otherwise
        """
        return snake.check_collision_with_self()