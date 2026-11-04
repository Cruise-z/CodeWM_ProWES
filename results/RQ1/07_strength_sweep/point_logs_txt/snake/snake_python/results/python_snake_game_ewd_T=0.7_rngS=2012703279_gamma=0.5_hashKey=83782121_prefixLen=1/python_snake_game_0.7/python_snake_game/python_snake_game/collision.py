"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    including snake-head with food, snake-head with itself, and
    snake-head with game boundaries.
    """
    
    def __init__(self, segment_size: int = 20, 
                 screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize the Collision handler with game dimensions.
        
        Args:
            segment_size: The width and height of each snake segment
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.segment_size = segment_size
        self.screen_width = screen_width
        self.screen_height = screen_height
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       food_position: Tuple[int, int],
                       snake_segments: List[Tuple[int, int]]) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            String indicating the type of collision:
            - "none" if no collision
            - "food" if snake head collides with food
            - "wall" if snake head hits boundary
            - "self" if snake head collides with itself
        """
        # Check if snake head hits the wall
        if (snake_head[0] < 0 or snake_head[0] >= self.screen_width or
            snake_head[1] < 0 or snake_head[1] >= self.screen_height):
            return "wall"
        
        # Check if snake head collides with food
        if snake_head == food_position:
            return "food"
        
        # Check if snake head collides with itself
        # Skip the head (index 0) since it will always match itself
        for i, segment in enumerate(snake_segments):
            if i > 0 and snake_head == segment:
                return "self"
        
        return "none"
    
    def check_food_collision(self, snake_head: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the food.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            food_position: Position of the food (x, y)
            
        Returns:
            True if collision occurs, False otherwise
        """
        return snake_head == food_position
    
    def check_wall_collision(self, snake_head: Tuple[int, int]) -> bool:
        """
        Check if the snake head collides with the game boundaries.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            
        Returns:
            True if collision with wall occurs, False otherwise
        """
        return (snake_head[0] < 0 or snake_head[0] >= self.screen_width or
                snake_head[1] < 0 or snake_head[1] >= self.screen_height)
    
    def check_self_collision(self, snake_head: Tuple[int, int], 
                           snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake head collides with any of its own segments.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision with self occurs, False otherwise
        """
        # Skip the head (index 0) since it will always match itself
        for i, segment in enumerate(snake_segments):
            if i > 0 and snake_head == segment:
                return True
        return False