"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

from typing import Tuple, List
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 cell_size: int = 20) -> None:
        """
        Initialize the Game with screen dimensions and cell size.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            cell_size: Size of each grid cell in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = cell_size
        
        # Initialize pygame display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(screen_width // cell_size // 2, 
                             screen_height // cell_size // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._food.generate_food(self._snake.segments)
        
        # Game state
        self._game_running = False
        self._score = 0
        
        # Clock for controlling frame rate
        self._clock = pygame.time.Clock()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the final game status
        """
        self._game_running = True
        
        while self._game_running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        return "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction control.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = Collision.check_collision(
            snake_head=self._snake.head,
            food_position=self._food.position,
            screen_width=self._screen_width,
            screen_height=self._screen_height,
            cell_size=self._cell_size,
            snake_segments=self._snake.segments
        )
        
        # Handle collisions
        if collision_type == 'wall' or collision_type == 'self':
            self._game_running = False
        elif collision_type == 'food':
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food(self._snake.segments)
            self._score += 1
    
    def _render(self) -> None:
        """
        Render the game screen with all visual elements.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0] * self._cell_size,
                self._food.position[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
        )
        
        # Update display
        pygame.display.flip()