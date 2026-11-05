"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle and manages the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """Orchestrates the main game loop and manages game state."""
    
    def __init__(self, 
                 screen_size: Tuple[int, int] = (800, 600),
                 grid_size: Tuple[int, int] = (20, 15),
                 fps: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            fps: Frames per second for the game loop
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._fps = fps
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size)
        self._collision = Collision()
        
        # Game state
        self._running = False
        self._score = 0
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            A string indicating the outcome of the game ("quit" or "game_over")
        """
        # Initialize pygame
        pygame.init()
        
        # Create the game window
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Set up font for score display
        font = pygame.font.Font(None, 36)
        
        # Start the game loop
        self._running = True
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render(screen, font)
            
            # Control frame rate
            clock.tick(self._fps)
        
        # Clean up
        pygame.quit()
        return "quit" if not self._running else "game_over"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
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
        
        # Change direction if valid key was pressed
        if key in directions:
            self._snake.change_direction(directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_position = self._snake.get_head()
        snake_body = self._snake.get_body()
        food_position = self._food.get_position()
        
        # Check wall collision
        if self._collision.check_wall_collision(head_position, self._grid_size):
            self._running = False
            return
        
        # Check self collision
        if self._collision.check_self_collision(snake_body):
            self._running = False
            return
        
        # Check food collision
        if self._collision.check_food_collision(head_position, food_position):
            # Grow the snake and increase score
            self._snake.grow()
            self._score += 1
            
            # Generate new food
            self._food.generate_food(snake_body)
    
    def _render(self, screen: pygame.Surface, font: pygame.font.Font) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: The pygame surface to render to
            font: The font to use for text rendering
        """
        # Fill screen with black background
        screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * (self._screen_size[0] // self._grid_size[0]),
                    segment[1] * (self._screen_size[1] // self._grid_size[1]),
                    self._screen_size[0] // self._grid_size[0],
                    self._screen_size[1] // self._grid_size[1]
                )
            )
        
        # Draw food
        food_position = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                food_position[0] * (self._screen_size[0] // self._grid_size[0]),
                food_position[1] * (self._screen_size[1] // self._grid_size[1]),
                self._screen_size[0] // self._grid_size[0],
                self._screen_size[1] // self._grid_size[1]
            )
        )
        
        # Draw score
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()