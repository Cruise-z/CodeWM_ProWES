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
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, controls the game loop, and coordinates
    between different game components like snake movement, food generation,
    and collision detection.
    """
    
    def __init__(self, 
                 grid_size: Tuple[int, int] = (20, 20),
                 initial_snake_position: Tuple[int, int] = (10, 10),
                 initial_direction: Tuple[int, int] = (1, 0),
                 window_size: Tuple[int, int] = (600, 600)) -> None:
        """
        Initialize the Game with specified parameters.
        
        Args:
            grid_size: Dimensions of the game grid (width, height).
            initial_snake_position: Starting position of the snake head.
            initial_direction: Initial movement direction of the snake.
            window_size: Size of the game window (width, height).
        """
        self._grid_size = grid_size
        self._window_size = window_size
        
        # Initialize game components
        self._snake = Snake(initial_position=initial_snake_position, 
                           initial_direction=initial_direction)
        self._food = Food(grid_size=grid_size)
        self._collision = Collision(grid_size=grid_size)
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize Pygame
        pygame.init()
        self._screen = pygame.display.set_mode(window_size)
        pygame.display.set_caption("Snake Game")
        self._clock = pygame.time.Clock()
        
        # Set up font for score display
        self._font = pygame.font.Font(None, 36)
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            int: Current score value.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game has ended.
        
        Returns:
            bool: True if game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if game exits normally.
        """
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # Adjust speed here (frames per second)
        
        # Clean up
        pygame.quit()
        
        if self._game_over:
            return "game_over"
        return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code.
        """
        # Map keys to directions
        key_directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        if key in key_directions:
            self._snake.change_direction(key_directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food checking, and collision detection.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Increase score
            self._score += 1
            # Generate new food
            self._food.generate_food(self._snake.segments)
        
        # Check for collisions
        if (self._collision.check_collision(self._snake, self._food) or
            self._collision.check_boundary_collision(self._snake)):
            self._game_over = True
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        segment_size = (
            self._window_size[0] // self._grid_size[0],
            self._window_size[1] // self._grid_size[1]
        )
        
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment.x * segment_size[0],
                segment.y * segment_size[1],
                segment_size[0],
                segment_size[1]
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)  # Green snake
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position.x * segment_size[0],
            self._food.position.y * segment_size[1],
            segment_size[0],
            segment_size[1]
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)  # Red food
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press ESC to quit.", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_size[0]//2, self._window_size[1]//2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update display
        pygame.display.flip()