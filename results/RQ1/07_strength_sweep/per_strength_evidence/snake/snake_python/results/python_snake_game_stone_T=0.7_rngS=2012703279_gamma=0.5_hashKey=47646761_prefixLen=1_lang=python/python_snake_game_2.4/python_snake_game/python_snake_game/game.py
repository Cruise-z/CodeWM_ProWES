"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing game components,
handling the main game loop, processing user input, updating game state, and rendering
the game display.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game flow and manages game components.
    
    This class handles the main game loop, user input processing, game state updates,
    and rendering of the game elements.
    """
    
    def __init__(self, board_width: int = 20, board_height: int = 15):
        """
        Initialize the game with specified board dimensions.
        
        Args:
            board_width: The width of the game board in grid cells (default: 20)
            board_height: The height of the game board in grid cells (default: 15)
        """
        # Game board dimensions
        self._board_width = board_width
        self._board_height = board_height
        
        # Game components
        self._snake: Snake = Snake(
            initial_position=(board_width // 2, board_height // 2)
        )
        self._food: Food = Food(board_width, board_height)
        self._collision: Collision = Collision(board_width, board_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Pygame setup
        self._screen = None
        self._clock = None
        self._cell_size = 30  # Size of each cell in pixels
        
    def _setup_display(self) -> None:
        """Set up the Pygame display and clock."""
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode(
            (self._board_width * self._cell_size, 
             self._board_height * self._cell_size)
        )
        self._clock = pygame.time.Clock()
    
    def _handle_input(self) -> None:
        """Process user input for snake direction changes."""
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        direction_map = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Change direction based on pressed keys
        for key, direction in direction_map.items():
            if keys[key]:
                self._snake.change_direction(direction)
                break  # Only process the first pressed directional key
    
    def _update_game_state(self) -> None:
        """Update the game state including snake movement and collision checks."""
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_self(self._snake) or
            self._collision.check_collision_with_boundaries(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color for snake
                (x * self._cell_size, y * self._cell_size, 
                 self._cell_size, self._cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color for food
            (food_x * self._cell_size, food_y * self._cell_size, 
             self._cell_size, self._cell_size)
        )
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("game_over" or "quit")
        """
        # Initialize Pygame and set up display
        pygame.init()
        self._setup_display()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    return "quit"
            
            # Process input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Game over handling
        if self._game_over:
            print(f"Game Over! Final Score: {self._score}")
            return "game_over"
        
        # Clean up
        pygame.quit()
        return "quit"