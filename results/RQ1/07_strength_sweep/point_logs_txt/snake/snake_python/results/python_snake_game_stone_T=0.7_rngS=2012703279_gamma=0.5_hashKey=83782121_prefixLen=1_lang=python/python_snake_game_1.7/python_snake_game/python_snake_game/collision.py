"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    such as snake-self collision, food collision, and boundary collision.
    """
    
    def __init__(self, grid_size: int = 20, screen_width: int = 800, 
                 screen_height: int = 600) -> None:
        """
        Initialize collision detector with game parameters.
        
        Args:
            grid_size: The size of each grid cell
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.grid_size = grid_size
        self.screen_width = screen_width
        self.screen_height = screen_height
    
    def check_collision(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the food.
        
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
    
    def check_boundary_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has hit any boundary.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if snake head hits boundary, False otherwise
        """
        if not snake_segments:
            return False
            
        head = snake_segments[0]
        head_x, head_y = head
        
        # Check if head is outside screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
    
    def check_self_collision(self, snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake_segments: List of snake segment positions
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        if not snake_segments or len(snake_segments) < 2:
            return False
            
        head = snake_segments[0]
        # Check if head position matches any body segment (excluding head itself)
        for segment in snake_segments[1:]:
            if head == segment:
                return True
        return False
    
    def check_game_over(self, snake_segments: List[Tuple[int, int]], 
                       food_position: Tuple[int, int]) -> bool:
        """
        Check if the game is over due to any collision.
        
        Args:
            snake_segments: List of snake segment positions
            food_position: Position of the food
            
        Returns:
            True if game is over, False otherwise
        """
        return (self.check_boundary_collision(snake_segments) or 
                self.check_self_collision(snake_segments))