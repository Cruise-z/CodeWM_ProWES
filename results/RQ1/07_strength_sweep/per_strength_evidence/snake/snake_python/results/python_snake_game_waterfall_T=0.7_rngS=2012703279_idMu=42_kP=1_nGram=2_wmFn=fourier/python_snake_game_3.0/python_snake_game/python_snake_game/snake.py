"""
Snake entity implementation for the Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake Game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in a given direction.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self.direction = pygame.K_RIGHT  # Default direction is right
        self.segments: List[Tuple[int, int]] = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        The head moves according to the current direction, and the tail
        segment is removed to simulate movement.
        """
        # Get the current head position
        head_x, head_y = self.segments[0]
        
        # Calculate new head position based on direction
        if self.direction == pygame.K_UP:
            new_head = (head_x, head_y - self.segment_size)
        elif self.direction == pygame.K_DOWN:
            new_head = (head_x, head_y + self.segment_size)
        elif self.direction == pygame.K_LEFT:
            new_head = (head_x - self.segment_size, head_y)
        elif self.direction == pygame.K_RIGHT:
            new_head = (head_x + self.segment_size, head_y)
        else:
            # If direction is invalid, keep current head position
            new_head = (head_x, head_y)
            
        # Add new head position to the beginning of segments
        self.segments.insert(0, new_head)
        
        # Remove the last segment to maintain snake length
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position,
        effectively increasing the snake's length by one segment.
        """
        # Get the current tail position
        tail_x, tail_y = self.segments[-1]
        
        # Add new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: int) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction to set (pygame.K_UP, pygame.K_DOWN, etc.)
        """
        # Prevent 180-degree turns (can't go opposite direction)
        if (
            (new_direction == pygame.K_UP and self.direction != pygame.K_DOWN) or
            (new_direction == pygame.K_DOWN and self.direction != pygame.K_UP) or
            (new_direction == pygame.K_LEFT and self.direction != pygame.K_RIGHT) or
            (new_direction == pygame.K_RIGHT and self.direction != pygame.K_LEFT)
        ):
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
        
    def get_all_segments(self) -> List[Tuple[int, int]]:
        """
        Get all the segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing all snake segments
        """
        return self.segments[:]