"""
Snake entity module for the Snake Game.

This module implements the Snake class which handles the snake's movement,
growth, and position management within the game.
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
                 segment_size: int = 20, 
                 initial_length: int = 3):
        """
        Initialize the Snake with its starting position and properties.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
            initial_length: The number of segments the snake starts with
        """
        self.segment_size = segment_size
        self.segments: List[Tuple[int, int]] = []
        
        # Initialize snake body segments
        for i in range(initial_length):
            self.segments.append((
                initial_position[0] - i * segment_size,
                initial_position[1]
            ))
        
        # Direction the snake is currently moving
        self.direction = "RIGHT"
        self.next_direction = "RIGHT"
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the snake's direction.
        The head moves according to the current direction, and each subsequent
        segment follows the previous one.
        """
        # Update direction
        self.direction = self.next_direction
        
        # Calculate new head position based on direction
        head_x, head_y = self.segments[0]
        
        if self.direction == "UP":
            head_y -= self.segment_size
        elif self.direction == "DOWN":
            head_y += self.segment_size
        elif self.direction == "LEFT":
            head_x -= self.segment_size
        elif self.direction == "RIGHT":
            head_x += self.segment_size
            
        # Create new head
        new_head = (head_x, head_y)
        
        # Add new head to beginning of segments list
        self.segments = [new_head] + self.segments[:-1]
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it consumes food. The new segment is added
        at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail_x, tail_y = self.segments[-1]
        
        # Add new segment at the tail position
        self.segments.append((tail_x, tail_y))
        
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction if valid.
        
        Prevents 180-degree turns (e.g., from UP to DOWN or LEFT to RIGHT).
        
        Args:
            new_direction: The intended direction of movement ("UP", "DOWN", "LEFT", "RIGHT")
        """
        # Only allow turning if it's not opposite to current direction
        if (
            (new_direction == "UP" and self.direction != "DOWN") or
            (new_direction == "DOWN" and self.direction != "UP") or
            (new_direction == "LEFT" and self.direction != "RIGHT") or
            (new_direction == "RIGHT" and self.direction != "LEFT")
        ):
            self.next_direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head as a tuple.
        """
        return self.segments[0]
        
    def get_body_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake body segments except the head.
        
        Returns:
            A list of tuples containing the x, y coordinates of each body segment.
        """
        return self.segments[1:]
        
    def get_all_positions(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments (head and body).
        
        Returns:
            A list of tuples containing the x, y coordinates of each segment.
        """
        return self.segments[:]
        
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same position
        as any of its body segments.
        
        Returns:
            True if collision detected, False otherwise.
        """
        head = self.get_head_position()
        body = self.get_body_positions()
        
        return head in body
        
    def draw(self, surface: pygame.Surface, color: Tuple[int, int, int] = (0, 255, 0)) -> None:
        """
        Draw the snake on the given surface.
        
        Args:
            surface: The pygame surface to draw the snake on
            color: RGB color tuple for drawing the snake segments
        """
        for segment in self.segments:
            pygame.draw.rect(
                surface, 
                color, 
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )