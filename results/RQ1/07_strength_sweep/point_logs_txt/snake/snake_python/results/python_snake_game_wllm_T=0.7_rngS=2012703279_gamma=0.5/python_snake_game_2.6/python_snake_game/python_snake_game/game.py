"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Orchestrates the main game logic and flow.
    
    This class manages the game state, handles user input,
    updates game entities, and controls the game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with screen dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        self.snake = None
        self.food = None
        self.running = False
        
        # Game constants
        self.segment_size = 20
        self.grid_size = (
            self.screen_width // self.segment_size,
            self.screen_height // self.segment_size
        )
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize game entities with default values."""
        # Create snake at center of screen
        initial_snake_pos = (
            self.screen_width // 2 // self.segment_size * self.segment_size,
            self.screen_height // 2 // self.segment_size * self.segment_size
        )
        self.snake = Snake(initial_snake_pos, self.segment_size)
        
        # Create food
        self.food = Food(self.grid_size, self.segment_size)

    def _handle_input(self) -> None:
        """Process user input for snake direction changes."""
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Change direction based on key presses
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        # Move the snake
        self.snake.move()
        
        # Check collisions
        collision_result = Collision.check_collision(
            self.snake.head,
            self.snake.segments,
            self.food.position,
            (self.screen_width, self.screen_height)
        )
        
        # Handle food collision
        if collision_result["food_collision"]:
            self.snake.grow()
            self.food.generate_food(self.snake.segments)
        
        # Handle boundary or self collision
        if collision_result["boundary_collision"] or collision_result["self_collision"]:
            self.running = False

    def _draw_game_elements(self) -> None:
        """Draw all visible game elements on the screen."""
        # Clear screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.segments:
            rect = pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            pygame.draw.rect(self.screen, (0, 255, 0), rect)
        
        # Draw food
        pygame.draw.rect(self.screen, (255, 0, 0), self.food.get_rect())
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, sets up the game window, and manages
        the game execution until the game ends.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Start the game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Process input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_game_elements()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()