"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions,
    snake-boundary collisions, and snake-self collisions.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of each grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the snake head collides with the food, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_body: list) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_head: The (x, y) coordinates of the snake's head
            snake_body: List of (x, y) coordinates for the snake's body segments
            
        Returns:
            True if the snake head collides with any body segment, False otherwise
        """
        return snake_head in snake_body