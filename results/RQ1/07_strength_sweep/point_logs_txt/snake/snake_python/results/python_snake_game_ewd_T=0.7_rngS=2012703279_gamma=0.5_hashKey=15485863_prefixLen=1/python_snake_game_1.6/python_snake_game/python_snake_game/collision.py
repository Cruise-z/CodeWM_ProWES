"""
Collision detection module for the Python Snake Game.

This module implements the collision detection logic for the Snake game,
including wall collisions, self-collisions, and food collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as wall collisions, self-collisions,
    and food collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
            segment_size: The size of each grid cell in pixels
        """
        self.grid_size = grid_size
        self.segment_size = segment_size
    
    def check_wall_collision(self, head_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the wall.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            
        Returns:
            True if the head is outside the grid boundaries, False otherwise
        """
        head_x, head_y = head_position
        grid_width, grid_height = self.grid_size
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height)
    
    def check_self_collision(self, head_position: Tuple[int, int], 
                           segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            segments: A list of (x, y) coordinates representing all snake segments
            
        Returns:
            True if the head collides with any body segment, False otherwise
        """
        # Skip checking the head against itself
        for i, segment in enumerate(segments):
            if i == 0:  # Skip head
                continue
            if segment == head_position:
                return True
        return False
    
    def check_food_collision(self, head_position: Tuple[int, int], 
                           food_position: Tuple[int, int]) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            head_position: The (x, y) coordinates of the snake's head
            food_position: The (x, y) coordinates of the food
            
        Returns:
            True if the head is at the same position as the food, False otherwise
        """
        return head_position == food_position