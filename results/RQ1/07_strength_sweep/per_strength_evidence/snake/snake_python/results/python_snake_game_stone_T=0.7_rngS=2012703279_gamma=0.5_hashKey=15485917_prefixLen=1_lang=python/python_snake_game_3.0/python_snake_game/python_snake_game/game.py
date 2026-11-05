"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
various components of the snake game including the snake, food,
and collision detection.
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
            initial_position=(screen_width // 2, screen_height // 2)
        )
        self._food = Food(screen_width, screen_height, cell_size)
        self._food.generate_food(self._snake.segments)
        
        # Game state
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Game constants
        self._game_speed = 10  # Frames per second
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the final game status ('quit' or 'game_over')
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            if not self._game_over:
                # Update game state
                self._update_game_state()
            
            # Render the game
            self._render_game()
            
            # Control game speed
            self._clock.tick(self._game_speed)
        
        return "quit" if not self._game_over else "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pressed key code
        """
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change snake direction if valid key pressed
        if key in directions:
            self._snake.change_direction(directions[key])
    
    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_result = Collision.check_collision(
            snake_head=self._snake.head,
            food_position=self._food.position,
            screen_width=self._screen_width,
            screen_height=self._screen_height,
            snake_segments=self._snake.segments
        )
        
        # Handle different collision types
        if collision_result == 'boundary' or collision_result == 'self':
            self._game_over = True
        elif collision_result == 'food':
            # Snake ate food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
    
    def _render_game(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._cell_size, self._cell_size)
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0],
                self._food.position[1],
                self._cell_size,
                self._cell_size
            )
        )
        
        # Update display
        pygame.display.flip()