"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check collisions between the snake and food,
    as well as snake self-collision.
    """

    def __init__(self, grid_size: int = 20) -> None:
        """
        Initialize the collision detector with grid size.
        
        Args:
            grid_size: Size of the grid cells in pixels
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
            True if snake head collides with food, False otherwise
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
            True if snake collides with itself, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any other segment position
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False

    def check_boundary_collision(self, snake_head: Tuple[int, int], 
                                screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has hit the game boundaries.
        
        Args:
            snake_head: Position of the snake's head
            screen_width: Width of the game screen
            screen_height: Height of the game screen
            
        Returns:
            True if snake hits boundary, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check if head is outside screen boundaries
        if head_x < 0 or head_x >= screen_width or head_y < 0 or head_y >= screen_height:
            return True
        return False