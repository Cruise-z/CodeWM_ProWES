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
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
            segment_size: The width and height of each snake segment.
            initial_length: The initial length of the snake.
        """
        self.segment_size = segment_size
        self.direction = (1, 0)  # Start moving right
        self.segments = []
        
        # Initialize snake body segments
        for i in range(initial_length):
            segment_x = initial_position[0] - i * segment_size
            segment_y = initial_position[1]
            self.segments.append(pygame.Rect(segment_x, segment_y, segment_size, segment_size))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The method updates the position of each segment by shifting them forward
        and updating the head position based on the current direction.
        """
        # Save the current head position
        head_rect = self.segments[0]
        
        # Calculate new head position
        new_head_x = head_rect.x + self.direction[0] * self.segment_size
        new_head_y = head_rect.y + self.direction[1] * self.segment_size
        
        # Create new head segment
        new_head = pygame.Rect(new_head_x, new_head_y, self.segment_size, self.segment_size)
        
        # Shift all segments forward
        for i in range(len(self.segments) - 1, 0, -1):
            self.segments[i] = self.segments[i-1]
        
        # Update head position
        self.segments[0] = new_head
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment.
        """
        # Get the last segment (tail)
        tail_rect = self.segments[-1]
        
        # Create new segment at the tail position
        new_segment = pygame.Rect(tail_rect.x, tail_rect.y, self.segment_size, self.segment_size)
        self.segments.append(new_segment)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Args:
            new_direction: A tuple representing the new direction (dx, dy).
                          Valid values are (-1, 0), (1, 0), (0, -1), (0, 1).
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_head(self) -> pygame.Rect:
        """
        Get the rectangle representing the snake's head.
        
        Returns:
            A pygame.Rect object representing the snake's head position.
        """
        return self.segments[0]
    
    def get_body(self) -> List[pygame.Rect]:
        """
        Get a list of rectangles representing the snake's body segments.
        
        Returns:
            A list of pygame.Rect objects representing each body segment.
        """
        return self.segments[1:]
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any body segment, False otherwise.
        """
        head = self.get_head()
        body = self.get_body()
        
        for segment in body:
            if head.colliderect(segment):
                return True
        return False
    
    def get_segments(self) -> List[pygame.Rect]:
        """
        Get all snake segments.
        
        Returns:
            A list of pygame.Rect objects representing all snake segments.
        """
        return self.segments[:]