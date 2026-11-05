"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in a specified direction.
    """
    
    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        
    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]
    
    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the positions of the snake's body segments.
        
        Returns:
            A list of (x, y) coordinates for each body segment
        """
        return self._segments[1:]
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Shift all segments to the next position
        self._segments = [new_head] + self._segments[:-1]
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added at the position of the current tail segment,
        effectively increasing the snake's length.
        """
        # Add a new segment at the position of the last segment (tail)
        tail = self._segments[-1]
        self._segments.append(tail)
    
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy 
                          are -1, 0, or 1 representing movement in x and y directions
        """
        # Prevent 180-degree turns (can't reverse directly into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction
    
    def get_positions(self) -> List[Tuple[int, int]]:
        """
        Get all positions occupied by the snake.
        
        Returns:
            A list of (x, y) coordinates for each segment of the snake
        """
        return self._segments.copy()
    
    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        head = self.head
        # Check if head position matches any body segment position
        for segment in self.body:
            if segment == head:
                return True
        return False
    
    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get the pygame rectangle representation of a segment at given position.
        
        Args:
            position: The (x, y) coordinate of the segment
            
        Returns:
            A pygame.Rect object representing the segment
        """
        x, y = position
        return pygame.Rect(x, y, self.segment_size, self.segment_size)
    
    def get_head_rect(self) -> pygame.Rect:
        """
        Get the pygame rectangle representation of the snake's head.
        
        Returns:
            A pygame.Rect object representing the snake's head
        """
        return self.get_rect(self.head)
    
    def get_body_rects(self) -> List[pygame.Rect]:
        """
        Get the pygame rectangle representations of all body segments.
        
        Returns:
            A list of pygame.Rect objects for each body segment
        """
        return [self.get_rect(segment) for segment in self.body]