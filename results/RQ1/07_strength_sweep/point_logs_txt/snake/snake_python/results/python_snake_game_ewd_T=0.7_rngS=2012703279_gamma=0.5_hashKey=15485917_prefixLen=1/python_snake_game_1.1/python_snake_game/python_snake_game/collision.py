"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for various types of collisions
    that can occur during gameplay, such as snake-food collisions and
    snake-boundary collisions.
    """

    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid segment in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size

    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        This method determines the type of collision that has occurred
        between the snake and other game elements.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions against
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurred
            - "food" if the snake ate the food
            - "boundary" if the snake hit a boundary
            - "self" if the snake collided with itself
        """
        # Check if snake hit the boundary
        if self._check_boundary_collision(snake):
            return "boundary"
            
        # Check if snake collided with itself
        if self._check_self_collision(snake):
            return "self"
            
        # Check if snake ate the food
        if self._check_food_collision(snake, food):
            return "food"
            
        return "none"

    def _check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has hit any boundary of the game area.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake has hit a boundary, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head position is outside the grid boundaries
        if (head_x < 0 or 
            head_x >= self.grid_size[0] or 
            head_y < 0 or 
            head_y >= self.grid_size[1]):
            return True
            
        return False

    def _check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Check if the snake's head collides with any of its body segments
        head = snake.head
        segments = snake.get_positions()[1:]  # Exclude head from body segments
        
        for segment in segments:
            if segment == head:
                return True
                
        return False

    def _check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check against
            
        Returns:
            True if the snake's head has collided with the food, False otherwise
        """
        return snake.head == food.get_position()