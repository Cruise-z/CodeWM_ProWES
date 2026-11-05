"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the game boundaries.
        
        Args:
            head_position: The current position of the snake's head
            
        Returns:
            True if the head is outside the grid boundaries, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = self._grid_size
        
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    def check_snake_collision(self, head_position: Tuple[int, int], 
                             snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake's head has collided with any part of its body.
        
        Args:
            head_position: The current position of the snake's head
            snake_segments: List of all snake segment positions
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        # Skip the first segment (head) when checking for collisions
        for segment in snake_segments[1:]:
            if head_position == segment:
                return True
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The current position of the snake's head
            food_position: The current position of the food
            
        Returns:
            True if the head and food occupy the same position, False otherwise
        """
        return head_position == food_position
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collision scenarios.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if any collision occurred, False otherwise
        """
        head_position = snake.get_head()
        snake_segments = snake.get_segments()
        food_position = food.get_position()
        
        # Check wall collision
        if self.check_wall_collision(head_position):
            return True
            
        # Check self collision
        if self.check_snake_collision(head_position, snake_segments):
            return True
            
        # Check food collision (this would trigger growth, not a "collision" in the game-over sense)
        # We don't return True for food collision since it's a valid game event
        return False