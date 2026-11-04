"""
Game orchestration module for the Snake Game.

This module implements the main game loop and orchestrates the interactions
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from pygame import Vector2

from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game logic.
    
    This class manages the game state, including the snake, food, and collision
    detection, and controls the main game loop.
    """
    
    def __init__(self, 
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (10, 10),
                 initial_snake_length: int = 3):
        """
        Initialize a new Game instance.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
            initial_snake_position: The starting position of the snake's head (x, y).
            initial_snake_length: The initial length of the snake.
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position, initial_snake_length)
        self._food = Food(grid_size)
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        
        # Set up display
        self._screen_width = 600
        self._screen_height = 600
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Set up clock for consistent frame rate
        self._clock = pygame.time.Clock()
        
        # Set up font for displaying score
        self._font = pygame.font.Font(None, 36)
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        # Generate initial food
        self._food.generate_food(self._snake.segments)
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -1))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, 1))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-1, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((1, 0))
            
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            self._check_collisions()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        return None
    
    def _check_collisions(self) -> None:
        """
        Check for various collision conditions and handle them appropriately.
        
        This method checks for food collection, boundary collisions, and self-collisions.
        """
        # Check if snake ate the food
        if Collision.check_collision(self._snake.head, self._food.position):
            self._snake.grow()
            self._food.generate_food(self._snake.segments)
        
        # Check boundary collision
        if Collision.check_boundary_collision(self._snake.head, self._grid_size):
            self._game_over = True
        
        # Check self collision
        if self._snake.collides_with_self():
            self._game_over = True
    
    def _draw(self) -> None:
        """
        Draw the current game state on the screen.
        
        This method clears the screen, draws the snake and food, and updates the display.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        segment_size = self._screen_width // self._grid_size[0]
        for segment in self._snake.segments:
            rect = pygame.Rect(segment[0] * segment_size, 
                              segment[1] * segment_size, 
                              segment_size, 
                              segment_size)
            pygame.draw.rect(self._screen, (0, 255, 0), rect)  # Green snake
        
        # Draw food
        food_rect = pygame.Rect(self._food.position[0] * segment_size,
                               self._food.position[1] * segment_size,
                               segment_size,
                               segment_size)
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)  # Red food
        
        # Draw score (simple text display)
        score_text = self._font.render(f"Score: {len(self._snake.segments) - 3}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()