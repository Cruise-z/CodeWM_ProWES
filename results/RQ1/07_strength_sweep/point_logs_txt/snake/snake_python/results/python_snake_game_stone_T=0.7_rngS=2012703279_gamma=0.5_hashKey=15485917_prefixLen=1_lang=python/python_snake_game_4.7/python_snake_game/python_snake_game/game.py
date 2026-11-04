"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
various components of the snake game including the snake, food,
and collision detection.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 cell_size: int = 20,
                 initial_snake_length: int = 3) -> None:
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            cell_size: Size of each grid cell in pixels
            initial_snake_length: Initial length of the snake in segments
        """
        # Game window setup
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Calculate grid dimensions based on screen size and cell size
        self._grid_width = screen_width // cell_size
        self._grid_height = screen_height // cell_size
        self._grid_size = (self._grid_width, self._grid_height)
        
        # Initialize game components
        self._snake = Snake(
            initial_position=(self._grid_width // 2, self._grid_height // 2),
            initial_length=initial_snake_length
        )
        self._food = Food(self._grid_size, cell_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Snake Game")
        
        # Font for score display
        self._font = pygame.font.Font(None, 36)
    
    def _handle_events(self) -> None:
        """
        Handle pygame events including keyboard input for direction changes.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Get snake head position
        snake_head = self._snake.get_head()
        
        # Check for collisions
        # With walls
        if Collision.check_collision_with_walls(snake_head, self._grid_size):
            self._game_over = True
            
        # With self
        if Collision.check_collision_with_self(self._snake.get_segments()):
            self._game_over = True
            
        # With food
        if Collision.check_collision_with_food(snake_head, self._food.get_position()):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _draw_game(self) -> None:
        """
        Draw all game elements including snake, food, and score.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw food
        self._food.draw(self._screen)
        
        # Draw snake
        for segment in self._snake.get_segments():
            x, y = segment
            rect = pygame.Rect(
                x * self._cell_size,
                y * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run_game(self) -> None:
        """
        Run the main game loop until game over.
        """
        while not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Show game over message
        self._screen.fill((0, 0, 0))
        game_over_text = self._font.render("Game Over! Press any key to exit.", True, (255, 255, 255))
        self._screen.blit(game_over_text, (self._screen_width//2 - 200, self._screen_height//2))
        pygame.display.flip()
        
        # Wait for a keypress before exiting
        waiting = True
        while waiting:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    waiting = False
                elif event.type == pygame.KEYDOWN:
                    waiting = False