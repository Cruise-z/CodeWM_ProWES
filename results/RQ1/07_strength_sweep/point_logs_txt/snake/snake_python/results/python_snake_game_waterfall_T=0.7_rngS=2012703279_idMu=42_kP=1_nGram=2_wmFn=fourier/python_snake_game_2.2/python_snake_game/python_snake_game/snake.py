"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """Represents the snake in the game."""
    
    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 initial_direction: Tuple[int, int] = (1, 0),
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head
            initial_direction: The initial direction of movement (dx, dy)
            segment_size: The size of each snake segment
        """
        self.segment_size = segment_size
        self.direction = initial_direction
        self.segments = [initial_position]
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the current direction.
        The head moves forward and the tail follows.
        """
        # Calculate new head position
        head_x, head_y = self.segments[0]
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self.segments.insert(0, new_head)
        
        # Remove the tail segment to maintain length
        self.segments.pop()
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the current tail position,
        effectively increasing the snake's length by one segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add a new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's direction, but prevent 180-degree turns.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
            
        Note:
            Prevents reversing directly into itself to avoid immediate collisions.
        """
        # Check if the new direction is opposite to current direction
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self.segments[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments except the head.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self.segments[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments including the head.
        
        Returns:
            A list of (x, y) coordinates for all segments
        """
        return self.segments[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has hit any part of its body, False otherwise
        """
        head = self.get_head_position()
        body = self.get_body_positions()
        
        return head in body
        
    def draw(self, screen: pygame.Surface) -> None:
        """
        Draw the snake on the given Pygame surface.
        
        Args:
            screen: The Pygame surface to draw on
        """
        for segment in self.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )