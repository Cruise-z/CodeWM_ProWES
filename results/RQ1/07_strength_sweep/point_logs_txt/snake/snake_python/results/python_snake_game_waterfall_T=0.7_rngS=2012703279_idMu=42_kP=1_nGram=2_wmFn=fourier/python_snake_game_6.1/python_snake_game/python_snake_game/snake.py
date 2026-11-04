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
        Initialize the Snake with its initial properties.
        
        Args:
            initial_position: The starting position of the snake's head (x, y).
            segment_size: The width and height of each snake segment.
            initial_length: The number of segments the snake starts with.
        """
        self.segment_size = segment_size
        self.direction = "RIGHT"
        self.next_direction = "RIGHT"
        self.segments = []
        
        # Initialize snake body segments
        for i in range(initial_length):
            segment_x = initial_position[0] - i * segment_size
            segment_y = initial_position[1]
            self.segments.append((segment_x, segment_y))
    
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment to follow the previous segment,
        with the head moving according to the current direction.
        """
        # Update direction
        self.direction = self.next_direction
        
        # Calculate new head position based on direction
        head_x, head_y = self.segments[0]
        if self.direction == "UP":
            new_head = (head_x, head_y - self.segment_size)
        elif self.direction == "DOWN":
            new_head = (head_x, head_y + self.segment_size)
        elif self.direction == "LEFT":
            new_head = (head_x - self.segment_size, head_y)
        elif self.direction == "RIGHT":
            new_head = (head_x + self.segment_size, head_y)
        
        # Insert new head at beginning of segments list
        self.segments.insert(0, new_head)
        
        # Remove tail segment (unless snake is growing)
        self.segments.pop()
    
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The new segment is added in the same position as the current tail segment.
        """
        tail = self.segments[-1]
        self.segments.append(tail)
    
    def change_direction(self, new_direction: str) -> None:
        """
        Change the snake's movement direction if valid.
        
        Prevents 180-degree turns (can't go directly opposite to current direction).
        
        Args:
            new_direction: The intended direction of movement ("UP", "DOWN", "LEFT", "RIGHT").
        """
        # Prevent 180-degree turns
        if (
            (new_direction == "UP" and self.direction != "DOWN") or
            (new_direction == "DOWN" and self.direction != "UP") or
            (new_direction == "LEFT" and self.direction != "RIGHT") or
            (new_direction == "RIGHT" and self.direction != "LEFT")
        ):
            self.next_direction = new_direction
    
    def get_head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head.
        """
        return self.segments[0]
    
    def get_body(self) -> List[Tuple[int, int]]:
        """
        Get the positions of all snake segments.
        
        Returns:
            A list of tuples representing each segment's x, y coordinates.
        """
        return self.segments[:]
    
    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise.
        """
        head = self.get_head()
        body_segments = self.get_body()[1:]  # Exclude head from body check
        
        return head in body_segments
    
    def draw(self, screen: pygame.Surface, color: Tuple[int, int, int] = (0, 255, 0)) -> None:
        """
        Draw the snake on the given screen surface.
        
        Args:
            screen: The pygame surface to draw the snake on.
            color: RGB color tuple for drawing the snake segments.
        """
        for segment in self.segments:
            pygame.draw.rect(
                screen,
                color,
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )