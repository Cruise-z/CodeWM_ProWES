"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int = 20, 
                       grid_height: int = 15) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake object to check collision for.
            food: The Food object to check collision with.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        # Check if snake head touches food
        if snake.head == food.position:
            return True
            
        # Check if snake collides with itself (head hits body)
        if len(snake.segments) > 1:
            # Get all segments except the head
            body_segments = snake.segments[1:]
            if snake.head in body_segments:
                return True
                
        # Check if snake hits the boundaries
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= grid_width or 
            head_y < 0 or head_y >= grid_height):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check self-collision for.
            
        Returns:
            bool: True if self-collision occurred, False otherwise.
        """
        if len(snake.segments) <= 1:
            return False
            
        # Check if head collides with any body segment
        head = snake.head
        body_segments = snake.segments[1:]
        
        return head in body_segments
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int = 20, 
                                grid_height: int = 15) -> bool:
        """
        Check if the snake has hit the boundaries of the game grid.
        
        Args:
            snake: The Snake object to check boundary collision for.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            bool: True if boundary collision occurred, False otherwise.
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for.
            food: The Food object to check collision with.
            
        Returns:
            bool: True if food collision occurred, False otherwise.
        """
        return snake.head == food.position