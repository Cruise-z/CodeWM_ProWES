"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the snake game.
    
    This class provides methods to check if the snake has collided
    with food or with itself.
    """

    def __init__(self, grid_size: int = 20) -> None:
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
    
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake_segments: List of snake segment positions
            food_position: Position of the food
            
        Returns:
            True if the snake head collides with food, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        return head == food_position
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if the snake head collides with any part of its body, False otherwise
        """
        if not snake_segments or len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding the head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False
    
    def check_wall_collision(self, head_position: Tuple[int, int], 
                           screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            head_position: Position of the snake's head
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            
        Returns:
            True if the snake head collides with screen boundaries, False otherwise
        """
        head_x, head_y = head_position
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
        return False