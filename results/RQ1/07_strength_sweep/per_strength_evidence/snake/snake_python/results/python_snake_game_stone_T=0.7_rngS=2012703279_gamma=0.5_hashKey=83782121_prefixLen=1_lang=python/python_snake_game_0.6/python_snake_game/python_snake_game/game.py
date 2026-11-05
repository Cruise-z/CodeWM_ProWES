"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, updates game objects, and handles
    the main game loop execution.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
        """
        # Game window dimensions
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Grid dimensions (in segments)
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Segment size in pixels
        self._segment_size = 20
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size,
                             self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        
        self._food = Food(
            grid_size=(self._grid_width, self._grid_height),
            segment_size=self._segment_size
        )
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        self._clock = pygame.time.Clock()
        
        # Colors
        self._black = (0, 0, 0)
        self._white = (255, 255, 255)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)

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

    def _update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        snake_head = self._snake.head
        boundaries = (self._screen_width, self._screen_height)
        
        # Check boundary collision
        if Collision.check_boundary_collision(snake_head, boundaries):
            self._game_over = True
            return
            
        # Check self collision
        if Collision.check_self_collision(self._snake.segments):
            self._game_over = True
            return
            
        # Check food collision
        if Collision.check_food_collision(snake_head, self._food.position, self._segment_size):
            # Grow snake and increase score
            self._snake.grow()
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.segments)

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Clear screen
        self._screen.fill(self._black)
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                self._green, 
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen, 
            self._red, 
            pygame.Rect(self._food.position[0], self._food.position[1], 
                      self._segment_size, self._segment_size)
        )
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering graphics until the game ends.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
        
        # Display game over message
        if self._game_over:
            font = pygame.font.Font(None, 36)
            text = font.render(f"Game Over! Score: {self._score}", True, self._white)
            text_rect = text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)