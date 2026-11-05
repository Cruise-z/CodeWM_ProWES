"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    Provides methods to check collisions between the snake's head and various
    game elements like food, boundaries, and the snake's own body.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_body: List[Tuple[int, int]],
                       boundaries: bool = True) -> Tuple[bool, str]:
        """
        Check for collisions between snake and game elements.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            snake_body: List of positions of snake body segments (x, y)
            boundaries: Whether to check boundary collisions
            
        Returns:
            A tuple containing (is_colliding, collision_type)
            collision_type can be 'boundary', 'self', 'food', or 'none'
        """
        # Check boundary collision
        if boundaries:
            head_x, head_y = snake_head
            if (head_x < 0 or head_x >= self.screen_width or
                head_y < 0 or head_y >= self.screen_height):
                return True, 'boundary'
        
        # Check self collision (body collision)
        if snake_head in snake_body:
            return True, 'self'
        
        # Check food collision
        if snake_head == food_position:
            return True, 'food'
        
        return False, 'none'
    
    def check_food_collision(self, snake_head: Tuple[int, int],
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake_head == food_position
    
    def check_boundary_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            
        Returns:
            True if snake head collides with boundaries, False otherwise
        """
        head_x, head_y = snake_head
        return (head_x < 0 or head_x >= self.screen_width or
                head_y < 0 or head_y >= self.screen_height)
    
    def check_self_collision(self, snake_head: Tuple[int, int],
                           snake_body: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with its own body.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_body: List of positions of snake body segments (x, y)
            
        Returns:
            True if snake head collides with body, False otherwise
        """
        return snake_head in snake_body