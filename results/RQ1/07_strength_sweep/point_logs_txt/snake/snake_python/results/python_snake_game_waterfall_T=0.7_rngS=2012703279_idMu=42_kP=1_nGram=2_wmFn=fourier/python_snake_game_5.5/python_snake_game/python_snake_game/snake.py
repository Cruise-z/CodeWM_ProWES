"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

import pygame
from typing import List, Tuple


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of multiple segments and can move in four directions:
    up, down, left, right. It grows when it eats food and can collide with itself.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20, initial_length: int = 3):
        """
        Initialize the Snake with an initial position, segment size, and length.
        
        Args:
            initial_position: The starting position of the snake (x, y).
            segment_size: The width and height of each snake segment.
            initial_length: The number of segments the snake starts with.
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = []
        
        # Initialize snake body segments
        for i in range(initial_length):
            x = initial_position[0] - i * segment_size
            y = initial_position[1]
            self.segments.append((x, y))
            
        # Direction the snake is currently moving
        self.direction = "RIGHT"

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail segment
        is removed to maintain the snake's length until it grows.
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
            
        # Add new head to front
        self.segments.insert(0, new_head)
        
        # Remove the tail (unless snake is growing)
        self.segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self.segments:
            return
            
        # Get the position of the tail segment
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))

    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: The new direction ('UP', 'DOWN', 'LEFT', 'RIGHT').
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction == "UP" and self.direction != "DOWN") or \
           (new_direction == "DOWN" and self.direction != "UP") or \
           (new_direction == "LEFT" and self.direction != "RIGHT") or \
           (new_direction == "RIGHT" and self.direction != "LEFT"):
            self.direction = new_direction

    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head.
        """
        if not self.segments:
            return (0, 0)
        return self.segments[0]

    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of (x, y) coordinates for each segment.
        """
        return self.segments.copy()

    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any part of its body,
            False otherwise.
        """
        if len(self.segments) < 2:
            return False
            
        head = self.get_head()
        # Check if head collides with any body segment
        for segment in self.segments[1:]:
            if segment == head:
                return True
        return False