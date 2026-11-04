"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The width and height of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        self.grow_pending: int = 0
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        is removed unless the snake is growing. If growing, the tail is
        not removed, effectively increasing the snake's length.
        """
        if not self.segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head
        self.segments.insert(0, new_head)
        
        # Remove tail if not growing
        if self.grow_pending > 0:
            self.grow_pending -= 1
        else:
            self.segments.pop()
            
    def grow(self) -> None:
        """
        Increase the snake's length by one segment.
        
        This method doesn't immediately add a segment to the snake.
        Instead, it marks that the snake should grow on the next move.
        """
        self.grow_pending += 1
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy
                          are -1, 0, or 1 representing movement in x and y axes
        """
        # Prevent 180-degree turns (can't reverse direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's segments.
        
        Returns:
            A list of (x, y) coordinates for each segment
        """
        return self.segments.copy()
        
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head_position()
        # Check if head collides with any body segment (excluding the head itself)
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False