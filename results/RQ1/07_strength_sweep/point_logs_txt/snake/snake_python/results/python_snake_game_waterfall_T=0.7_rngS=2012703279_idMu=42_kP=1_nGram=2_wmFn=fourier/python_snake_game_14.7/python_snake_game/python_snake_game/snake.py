"""
Snake entity module for the Snake Game.

This module implements the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = [initial_position]
        self.direction = "RIGHT"
        self.grow_pending = False
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the position of each segment based on the snake's
        current direction. The head moves while the tail follows.
        """
        if not self.segments:
            return
            
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        if self.direction == "UP":
            new_head = (head_x, head_y - self.segment_size)
        elif self.direction == "DOWN":
            new_head = (head_x, head_y + self.segment_size)
        elif self.direction == "LEFT":
            new_head = (head_x - self.segment_size, head_y)
        elif self.direction == "RIGHT":
            new_head = (head_x + self.segment_size, head_y)
        else:
            # Default to right if invalid direction
            new_head = (head_x + self.segment_size, head_y)
            
        # Insert new head at the beginning of segments
        self.segments.insert(0, new_head)
        
        # Remove the last segment unless we're growing
        if not self.grow_pending:
            self.segments.pop()
        else:
            # Reset grow flag after growing
            self.grow_pending = False
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake will have one more segment in the next move.
        """
        self.grow_pending = True
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction to set ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction == "UP" and self.direction != "DOWN") or \
           (new_direction == "DOWN" and self.direction != "UP") or \
           (new_direction == "LEFT" and self.direction != "RIGHT") or \
           (new_direction == "RIGHT" and self.direction != "LEFT"):
            self.direction = new_direction
    
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]
    
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all snake segment positions.
        
        Returns:
            A list of tuples representing each segment's position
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
        # Check if head collides with any body segment
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False